package com.example.util

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.ColorMatrix
import android.graphics.ColorMatrixColorFilter
import android.graphics.DashPathEffect
import android.graphics.Paint
import android.graphics.Rect
import android.graphics.RectF
import android.graphics.Typeface
import android.graphics.pdf.PdfDocument
import android.net.Uri
import android.os.Bundle
import android.os.CancellationSignal
import android.os.ParcelFileDescriptor
import android.print.PageRange
import android.print.PrintAttributes
import android.print.PrintDocumentAdapter
import android.print.PrintDocumentInfo
import android.print.PrintManager
import androidx.core.content.res.ResourcesCompat
import com.example.R
import com.example.data.CodeMode
import com.example.data.StoreProfile
import com.example.data.TransactionRecord
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.FileOutputStream
import kotlin.math.ceil
import kotlin.math.floor
import kotlin.math.max
import kotlin.math.min
import kotlin.math.roundToInt

object ReceiptRenderer {

    private const val MM_TO_PT = 72f / 25.4f
    private const val MIL_TO_PT = 72f / 1000f
    private const val THERMAL_THRESHOLD_PT = 90f * MM_TO_PT

    private data class RenderedReceipt(
        val bitmap: Bitmap,
        val safeBreakYs: List<Int>
    )

    private data class PageSlice(
        val srcTop: Int,
        val srcBottom: Int
    )

    fun renderReceiptBitmap(
        context: Context,
        tx: TransactionRecord,
        profile: StoreProfile
    ): Bitmap = renderReceiptInternal(context, tx, profile).bitmap

    private fun renderReceiptInternal(
        context: Context,
        tx: TransactionRecord,
        profile: StoreProfile
    ): RenderedReceipt {
        val wide = profile.paperWidth == "80"
        val density = 3
        val paperWidthPx = (if (wide) 344 else 268) * density
        val marginX = (if (wide) 18 else 14) * density
        val usableWidth = paperWidthPx - marginX * 2
        val center = paperWidthPx / 2f

        val baseFont = ResourcesCompat.getFont(context, R.font.jetbrains_mono) ?: Typeface.MONOSPACE
        val boldFont = Typeface.create(baseFont, Typeface.BOLD)

        val pStore = makePaint(boldFont, (if (wide) 13f else 12.2f) * density, Color.BLACK, Paint.Align.CENTER)
        val pBody = makePaint(baseFont, (if (wide) 10.8f else 10.2f) * density, Color.parseColor("#111827"))
        val pMuted = makePaint(baseFont, (if (wide) 9.6f else 9f) * density, Color.parseColor("#334155"))
        val pStrong = makePaint(boldFont, (if (wide) 11.2f else 10.5f) * density, Color.parseColor("#111827"))
        val pGrand = makePaint(boldFont, (if (wide) 12.4f else 11.6f) * density, Color.BLACK)
        val pDash = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#94A3B8")
            style = Paint.Style.STROKE
            strokeWidth = 1.1f * density
            pathEffect = DashPathEffect(floatArrayOf(5f * density, 4f * density), 0f)
        }

        val tr: (String) -> String = { k -> I18n.t(profile.lang, k) }
        val money: (Double) -> String = { amt -> Formatters.formatReceiptMoney(amt, profile.currency) }

        val logo = if (profile.showLogo && profile.hasLogo) ImageUtils.loadBitmap(profile.logoPath) else null
        val scanGraphic = when (profile.codeMode) {
            CodeMode.BARCODE -> {
                val barW = min(usableWidth - 8 * density, 232 * density).coerceAtLeast(120 * density)
                QrisUtils.generateCode39Bitmap(tx.invoiceNo, barW, 42 * density)
            }
            CodeMode.QR -> {
                val qrSize = min(usableWidth - 12 * density, 96 * density).coerceAtLeast(80 * density)
                QrisUtils.generateQrBitmap(tx.invoiceNo, qrSize)
            }
            CodeMode.NONE -> null
        }

        val storeTitle = profile.storeName.trim().uppercase()
        val contactLines = listOf(profile.address.trim(), profile.phone.trim()).filter { it.isNotEmpty() }
        val headerNote = if (profile.showHeaderNote) profile.headerNote.trim() else ""
        val footerNote = if (profile.showFooterNote) profile.footerNote.trim() else ""

        val infoRows = buildList {
            if (profile.showSku) add(tr("rcNoResi") to "#${tx.invoiceNo}")
            add(tr("rcDate") to Formatters.formatDateTime(tx.createdAtMillis))
            add(tr("rcCashier") to tx.cashier.ifBlank { profile.cashierName })
            if (tx.customer.isNotBlank()) add(tr("rcCustomer") to tx.customer)
            add(tr("rcMethod") to Formatters.receiptMethodLabel(tx, profile))
        }

        val commands = mutableListOf<(Canvas) -> Unit>()
        val safeBreaks = mutableListOf<Int>()
        val topPad = 20f * density
        val bottomPad = (if (profile.autoCut) 26f else 22f) * density
        var cursorY = topPad
        val gapLine = 3f * density
        val gapSm = 4f * density
        val gapRule = 10f * density
        val minColGap = 8f * density

        fun markSafeBreak() {
            val y = cursorY.roundToInt()
            if (safeBreaks.isEmpty() || y > safeBreaks.last() + 4) {
                safeBreaks.add(y)
            }
        }

        fun addRule() {
            cursorY += gapRule
            val lineY = cursorY
            commands.add { c ->
                c.drawLine(marginX.toFloat(), lineY, (paperWidthPx - marginX).toFloat(), lineY, pDash)
            }
            cursorY += gapRule
            markSafeBreak()
        }

        fun addCenteredBlock(text: String, paint: Paint, extraAfter: Float = gapLine) {
            val fm = paint.fontMetrics
            val ascent = -fm.top
            val lineH = fm.bottom - fm.top
            wrapText(text, paint, usableWidth).forEach { line ->
                val baseline = cursorY + ascent
                commands.add { c ->
                    paint.textAlign = Paint.Align.CENTER
                    c.drawText(line, center, baseline, paint)
                }
                cursorY += lineH + extraAfter
            }
        }

        fun addLeftBlock(text: String, paint: Paint, extraAfter: Float = 2f * density) {
            val fm = paint.fontMetrics
            val ascent = -fm.top
            val lineH = fm.bottom - fm.top
            wrapText(text, paint, usableWidth).forEach { line ->
                val baseline = cursorY + ascent
                commands.add { c ->
                    paint.textAlign = Paint.Align.LEFT
                    c.drawText(line, marginX.toFloat(), baseline, paint)
                }
                cursorY += lineH + extraAfter
            }
        }

        fun addKeyValue(left: String, right: String, lp: Paint, rp: Paint, after: Float = gapSm) {
            val lfm = lp.fontMetrics
            val rfm = rp.fontMetrics
            val ascent = max(-lfm.top, -rfm.top)
            val descent = max(lfm.bottom, rfm.bottom)
            val leftW = lp.measureText(left)
            val rightW = rp.measureText(right)

            if (leftW + minColGap + rightW <= usableWidth) {
                val baseline = cursorY + ascent
                commands.add { c ->
                    lp.textAlign = Paint.Align.LEFT
                    c.drawText(left, marginX.toFloat(), baseline, lp)
                    rp.textAlign = Paint.Align.RIGHT
                    c.drawText(right, (paperWidthPx - marginX).toFloat(), baseline, rp)
                }
                cursorY += ascent + descent + after
            } else if (rightW <= usableWidth * 0.62f) {
                val maxLeftW = max(20, (usableWidth - rightW - minColGap).toInt())
                val leftLines = wrapText(left, lp, maxLeftW)
                val lineH = lfm.bottom - lfm.top
                leftLines.forEachIndexed { idx, line ->
                    val baseline = cursorY + (if (idx == 0) ascent else -lfm.top)
                    commands.add { c ->
                        lp.textAlign = Paint.Align.LEFT
                        c.drawText(line, marginX.toFloat(), baseline, lp)
                        if (idx == 0) {
                            rp.textAlign = Paint.Align.RIGHT
                            c.drawText(right, (paperWidthPx - marginX).toFloat(), baseline, rp)
                        }
                    }
                    cursorY += (if (idx == 0) ascent + descent else lineH) + (if (idx == leftLines.lastIndex) after else 2f * density)
                }
            } else {
                addLeftBlock(left, lp, 1.5f * density)
                val rLineH = rfm.bottom - rfm.top
                val rightLines = wrapText(right, rp, usableWidth)
                rightLines.forEachIndexed { idx, line ->
                    val baseline = cursorY - rfm.top
                    commands.add { c ->
                        rp.textAlign = Paint.Align.RIGHT
                        c.drawText(line, (paperWidthPx - marginX).toFloat(), baseline, rp)
                    }
                    cursorY += rLineH + (if (idx == rightLines.lastIndex) after else 2f * density)
                }
            }
        }

        if (logo != null && logo.width > 0 && logo.height > 0) {
            val maxH = (profile.logoSize * density).toFloat()
            val maxW = usableWidth.toFloat()
            val scale = min(maxW / logo.width.toFloat(), maxH / logo.height.toFloat())
            val lw = max(1, (logo.width * scale).roundToInt())
            val lh = max(1, (logo.height * scale).roundToInt())
            val top = cursorY.roundToInt()
            val left = (paperWidthPx - lw) / 2
            val dst = Rect(left, top, left + lw, top + lh)
            commands.add { c ->
                val imgPaint = Paint(Paint.ANTI_ALIAS_FLAG or Paint.FILTER_BITMAP_FLAG)
                if (profile.logoGrayscale) {
                    imgPaint.colorFilter = ColorMatrixColorFilter(ColorMatrix().apply { setSaturation(0f) })
                }
                c.drawBitmap(logo, null, dst, imgPaint)
            }
            cursorY += lh + 10f * density
            markSafeBreak()
        }

        if (storeTitle.isNotEmpty()) addCenteredBlock(storeTitle, pStore)
        contactLines.forEach { addCenteredBlock(it, pMuted, 2.5f * density) }
        if (headerNote.isNotEmpty()) {
            cursorY += gapSm
            addCenteredBlock(headerNote, pMuted, 2.5f * density)
        }

        addRule()
        addCenteredBlock(tr("rcHeading"), pStrong)
        cursorY += 2f * density
        infoRows.forEach { (k, v) -> addKeyValue(k, v, pMuted, pMuted) }

        addRule()
        tx.items.forEach { item ->
            val prefix = if (profile.showSku && item.sku.isNotBlank()) "[${item.sku}] " else ""
            addLeftBlock(prefix + item.name, pStrong)
            val gross = item.price * item.qty
            addKeyValue("${item.qty} × ${money(item.price)}", money(gross), pMuted, pStrong, 3f * density)
            if (item.discount > 0.0) {
                addKeyValue(tr("rcDiscount"), "-${money(min(gross, item.discount))}", pMuted, pMuted, 3f * density)
            }
            cursorY += 4f * density
            markSafeBreak()
        }

        addRule()
        if (tx.discount > 0.0) {
            addKeyValue(tr("rcSubtotal"), money(tx.subtotal), pBody, pBody)
            addKeyValue(tr("rcDiscount"), "-${money(tx.discount)}", pBody, pBody)
        }
        addKeyValue(tr("rcTotal"), money(tx.total), pGrand, pGrand, 6f * density)
        addKeyValue(tr("rcPay"), money(tx.paid), pBody, pBody)
        addKeyValue(tr("rcChange"), money(tx.change), pBody, pBody)
        cursorY += 2f * density
        addKeyValue(tr("rcStatus"), tr("rcStatusOk"), pStrong, pStrong)
        markSafeBreak()

        if (scanGraphic != null) {
            addRule()
            val top = cursorY.roundToInt()
            val maxGraphicW = usableWidth
            val drawW = min(scanGraphic.width, maxGraphicW)
            val drawH = max(1, (scanGraphic.height.toFloat() * drawW / max(1, scanGraphic.width)).roundToInt())
            val left = (paperWidthPx - drawW) / 2
            val dst = Rect(left, top, left + drawW, top + drawH)
            commands.add { c ->
                val p = Paint(Paint.DITHER_FLAG).apply { isFilterBitmap = false }
                c.drawBitmap(scanGraphic, null, dst, p)
            }
            cursorY += drawH + 6f * density
            addCenteredBlock(tx.invoiceNo, pMuted)
            markSafeBreak()
        }

        if (footerNote.isNotEmpty()) {
            cursorY += 6f * density
            addCenteredBlock(footerNote, pMuted, 2.5f * density)
            markSafeBreak()
        }

        if (profile.autoCut) {
            cursorY += 10f * density
            val cutY = cursorY
            commands.add { c ->
                c.drawLine(marginX.toFloat(), cutY, (paperWidthPx - marginX).toFloat(), cutY, pDash)
            }
            cursorY += 6f * density
            addCenteredBlock("✂ - - - ${tr("rcAutoCut")} - - -", pMuted)
        }

        val totalHeight = max(200 * density, ceil(cursorY + bottomPad).toInt())
        val output = Bitmap.createBitmap(paperWidthPx, totalHeight, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(output)
        canvas.drawColor(Color.WHITE)
        commands.forEach { drawCmd -> drawCmd(canvas) }

        logo?.recycle()
        scanGraphic?.recycle()

        return RenderedReceipt(
            bitmap = output,
            safeBreakYs = safeBreaks.filter { it in 1 until totalHeight }
        )
    }

    private fun makePaint(
        tf: Typeface,
        sizePx: Float,
        col: Int,
        align: Paint.Align = Paint.Align.LEFT
    ) = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        typeface = tf
        textSize = sizePx
        color = col
        textAlign = align
    }

    private fun wrapText(text: String, paint: Paint, maxW: Int): List<String> {
        val result = mutableListOf<String>()
        val safeMaxW = max(16f, maxW.toFloat())
        for (paragraph in text.split('\n')) {
            val trimmed = paragraph.trim()
            if (trimmed.isEmpty()) continue
            var line = ""
            for (word in trimmed.split(Regex("\\s+"))) {
                if (word.isEmpty()) continue
                val candidate = if (line.isEmpty()) word else "$line $word"
                if (paint.measureText(candidate) <= safeMaxW) {
                    line = candidate
                } else {
                    if (line.isNotEmpty()) {
                        result.add(line)
                        line = ""
                    }
                    if (paint.measureText(word) <= safeMaxW) {
                        line = word
                    } else {
                        // Break extra-long tokens so nothing overflows past margins
                        var chunk = ""
                        for (ch in word) {
                            val nextChunk = chunk + ch
                            if (chunk.isNotEmpty() && paint.measureText(nextChunk) > safeMaxW) {
                                result.add(chunk)
                                chunk = ch.toString()
                            } else {
                                chunk = nextChunk
                            }
                        }
                        line = chunk
                    }
                }
            }
            if (line.isNotEmpty()) result.add(line)
        }
        return result
    }

    private fun computePageSlices(
        bitmapHeight: Int,
        maxSliceHeightPx: Int,
        safeBreakYs: List<Int>
    ): List<PageSlice> {
        if (bitmapHeight <= maxSliceHeightPx || maxSliceHeightPx <= 0) {
            return listOf(PageSlice(0, bitmapHeight))
        }
        val slices = mutableListOf<PageSlice>()
        var currentTop = 0
        val minAdvance = (maxSliceHeightPx * 0.35f).roundToInt().coerceAtLeast(1)

        while (currentTop < bitmapHeight) {
            val hardBottom = currentTop + maxSliceHeightPx
            if (hardBottom >= bitmapHeight) {
                slices.add(PageSlice(currentTop, bitmapHeight))
                break
            }
            val snappedBottom = safeBreakYs.lastOrNull {
                it in (currentTop + minAdvance)..hardBottom
            } ?: hardBottom
            val safeBottom = max(currentTop + 1, min(bitmapHeight, snappedBottom))
            slices.add(PageSlice(currentTop, safeBottom))
            currentTop = safeBottom
        }
        return slices
    }

    suspend fun savePngToUri(
        context: Context,
        uri: Uri,
        tx: TransactionRecord,
        profile: StoreProfile
    ): Boolean = withContext(Dispatchers.IO) {
        var bmp: Bitmap? = null
        try {
            bmp = renderReceiptInternal(context, tx, profile).bitmap
            context.contentResolver.openOutputStream(uri)?.use { stream ->
                bmp.compress(Bitmap.CompressFormat.PNG, 100, stream)
            } ?: false
        } catch (_: Exception) {
            false
        } finally {
            bmp?.recycle()
        }
    }

    suspend fun savePdfToUri(
        context: Context,
        uri: Uri,
        tx: TransactionRecord,
        profile: StoreProfile
    ): Boolean = withContext(Dispatchers.IO) {
        var bmp: Bitmap? = null
        val pdf = PdfDocument()
        try {
            bmp = renderReceiptInternal(context, tx, profile).bitmap
            val widthMm = if (profile.paperWidth == "80") 80f else 58f
            val pageW = ceil(widthMm * MM_TO_PT).toInt()
            val outerPad = 4f
            val drawW = pageW - outerPad * 2f
            val drawH = drawW * bmp.height.toFloat() / max(1, bmp.width).toFloat()
            val pageH = ceil(drawH + outerPad * 2f).toInt()

            val page = pdf.startPage(PdfDocument.PageInfo.Builder(pageW, pageH, 1).create())
            page.canvas.drawColor(Color.WHITE)
            val dst = RectF(outerPad, outerPad, outerPad + drawW, outerPad + drawH)
            page.canvas.drawBitmap(bmp, null, dst, Paint(Paint.ANTI_ALIAS_FLAG or Paint.FILTER_BITMAP_FLAG))
            pdf.finishPage(page)

            val stream = context.contentResolver.openOutputStream(uri)
            if (stream != null) {
                stream.use { pdf.writeTo(it) }
                true
            } else {
                false
            }
        } catch (_: Exception) {
            false
        } finally {
            pdf.close()
            bmp?.recycle()
        }
    }

    private fun isPageRequested(pages: Array<out PageRange>?, pageIndex: Int): Boolean {
        if (pages == null || pages.isEmpty()) return true
        return pages.any { pageIndex in it.start..it.end }
    }

    fun printReceipt(context: Context, tx: TransactionRecord, profile: StoreProfile) {
        val manager = context.getSystemService(Context.PRINT_SERVICE) as? PrintManager ?: return
        val label = "KasirKu-${tx.invoiceNo}"
        manager.print(label, object : PrintDocumentAdapter() {
            private var cached: RenderedReceipt? = null
            private var pageWidthPt = 165
            private var pageHeightPt = 300
            private var padLeftPt = 0f
            private var padTopPt = 0f
            private var drawWidthPt = 165f
            private var slices: List<PageSlice> = emptyList()

            override fun onLayout(
                oldAttributes: PrintAttributes?,
                newAttributes: PrintAttributes,
                cancellationSignal: CancellationSignal?,
                callback: LayoutResultCallback,
                extras: Bundle?
            ) {
                if (cancellationSignal?.isCanceled == true) {
                    callback.onLayoutCancelled()
                    return
                }
                val rendered = cached ?: renderReceiptInternal(context, tx, profile).also {
                    cached = it
                }
                val bmp = rendered.bitmap
                val naturalWidthPt = (if (profile.paperWidth == "80") 80f else 58f) * MM_TO_PT
                val mediaSize = newAttributes.mediaSize

                if (mediaSize == null) {
                    val outerPad = 4f
                    pageWidthPt = ceil(naturalWidthPt).toInt()
                    drawWidthPt = pageWidthPt - outerPad * 2f
                    val drawH = drawWidthPt * bmp.height.toFloat() / max(1, bmp.width).toFloat()
                    pageHeightPt = ceil(drawH + outerPad * 2f).toInt()
                    padLeftPt = outerPad
                    padTopPt = outerPad
                    slices = listOf(PageSlice(0, bmp.height))
                } else {
                    val rawW = mediaSize.widthMils * MIL_TO_PT
                    val rawH = mediaSize.heightMils * MIL_TO_PT
                    pageWidthPt = max(72, floor(rawW).toInt())
                    pageHeightPt = max(72, floor(rawH).toInt())

                    val isThermal = rawW <= THERMAL_THRESHOLD_PT
                    val margins = newAttributes.minMargins
                    val minSide = if (isThermal) 2f else 18f
                    val minVert = if (isThermal) 4f else 20f

                    val mLeft = max(minSide, (margins?.leftMils ?: 0) * MIL_TO_PT)
                    val mRight = max(minSide, (margins?.rightMils ?: 0) * MIL_TO_PT)
                    val mTop = max(minVert, (margins?.topMils ?: 0) * MIL_TO_PT)
                    val mBottom = max(minVert, (margins?.bottomMils ?: 0) * MIL_TO_PT)

                    val availW = max(36f, pageWidthPt - mLeft - mRight)
                    val availH = max(36f, pageHeightPt - mTop - mBottom)

                    drawWidthPt = if (isThermal) {
                        availW
                    } else {
                        min(availW, naturalWidthPt)
                    }
                    // Center receipt horizontally within the printable area
                    padLeftPt = mLeft + (availW - drawWidthPt) / 2f
                    padTopPt = mTop

                    val scaleToPt = drawWidthPt / max(1, bmp.width).toFloat()
                    val totalDrawH = bmp.height * scaleToPt
                    slices = if (totalDrawH <= availH) {
                        listOf(PageSlice(0, bmp.height))
                    } else {
                        val maxSrcSliceH = max(1, floor(availH / scaleToPt).toInt())
                        computePageSlices(bmp.height, maxSrcSliceH, rendered.safeBreakYs)
                    }
                }

                val info = PrintDocumentInfo.Builder("$label.pdf")
                    .setContentType(PrintDocumentInfo.CONTENT_TYPE_DOCUMENT)
                    .setPageCount(slices.size)
                    .build()
                callback.onLayoutFinished(info, true)
            }

            override fun onWrite(
                pages: Array<out PageRange>?,
                destination: ParcelFileDescriptor,
                cancellationSignal: CancellationSignal?,
                callback: WriteResultCallback
            ) {
                val rendered = cached ?: renderReceiptInternal(context, tx, profile).also {
                    cached = it
                }
                val bmp = rendered.bitmap
                val pdf = PdfDocument()
                val writtenRanges = mutableListOf<PageRange>()
                try {
                    val scaleToPt = drawWidthPt / max(1, bmp.width).toFloat()
                    val imgPaint = Paint(Paint.ANTI_ALIAS_FLAG or Paint.FILTER_BITMAP_FLAG)

                    slices.forEachIndexed { index, slice ->
                        if (cancellationSignal?.isCanceled == true) {
                            callback.onWriteCancelled()
                            return
                        }
                        if (!isPageRequested(pages, index)) return@forEachIndexed

                        val page = pdf.startPage(
                            PdfDocument.PageInfo.Builder(pageWidthPt, pageHeightPt, index + 1).create()
                        )
                        page.canvas.drawColor(Color.WHITE)

                        val sliceH = max(1, slice.srcBottom - slice.srcTop)
                        val dstH = sliceH * scaleToPt
                        val srcRect = Rect(0, slice.srcTop, bmp.width, slice.srcBottom)
                        val dstRect = RectF(
                            padLeftPt,
                            padTopPt,
                            padLeftPt + drawWidthPt,
                            padTopPt + dstH
                        )
                        page.canvas.drawBitmap(bmp, srcRect, dstRect, imgPaint)
                        pdf.finishPage(page)
                        writtenRanges.add(PageRange(index, index))
                    }

                    FileOutputStream(destination.fileDescriptor).use { pdf.writeTo(it) }
                    val resultRanges = if (writtenRanges.isEmpty()) {
                        arrayOf(PageRange.ALL_PAGES)
                    } else {
                        writtenRanges.toTypedArray()
                    }
                    callback.onWriteFinished(resultRanges)
                } catch (ex: Exception) {
                    callback.onWriteFailed(ex.message)
                } finally {
                    pdf.close()
                }
            }

            override fun onFinish() {
                cached?.bitmap?.recycle()
                cached = null
            }
        }, null)
    }
}
