package com.example.util

import android.content.Context
import android.net.Uri
import com.example.data.TransactionRecord
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.util.zip.ZipEntry
import java.util.zip.ZipOutputStream

/**
 * Generates a real valid OOXML .xlsx spreadsheet (Zip + SpreadsheetML)
 * without requiring heavy third-party Apache POI dependencies.
 */
object ExcelExporter {

    suspend fun exportTransactionsXlsx(
        context: Context,
        uri: Uri,
        transactions: List<TransactionRecord>
    ): Boolean = withContext(Dispatchers.IO) {
        try {
            val out = context.contentResolver.openOutputStream(uri) ?: return@withContext false
            val headers = listOf("No Resi", "Tanggal", "Kasir", "Pelanggan", "Metode", "Qty", "Subtotal", "Diskon", "Total", "Modal", "Laba", "Bayar", "Kembali")

            val sheetRows = buildString {
                append(rowXml(1, headers.map { cellStringXml(it) }))
                transactions.forEachIndexed { idx, tx ->
                    val r = idx + 2
                    val profit = tx.total - tx.costTotal
                    val cells = listOf(
                        cellStringXml(tx.invoiceNo),
                        cellStringXml(Formatters.formatDateTime(tx.createdAtMillis)),
                        cellStringXml(tx.cashier),
                        cellStringXml(tx.customer),
                        cellStringXml(tx.method),
                        cellNumberXml(tx.totalQty.toDouble()),
                        cellNumberXml(tx.subtotal),
                        cellNumberXml(tx.discount),
                        cellNumberXml(tx.total),
                        cellNumberXml(tx.costTotal),
                        cellNumberXml(profit),
                        cellNumberXml(tx.paid),
                        cellNumberXml(tx.change)
                    )
                    append(rowXml(r, cells))
                }
            }

            val sheetXml = """
                <?xml version="1.0" encoding="UTF-8" standalone="yes"?>
                <worksheet xmlns="http://schemas.openxmlformats.org/spreadsheetml/2006/main">
                  <cols>
                    <col min="1" max="1" width="18" customWidth="1"/>
                    <col min="2" max="2" width="21" customWidth="1"/>
                    <col min="3" max="4" width="16" customWidth="1"/>
                    <col min="5" max="5" width="13" customWidth="1"/>
                    <col min="6" max="6" width="8" customWidth="1"/>
                    <col min="7" max="13" width="14" customWidth="1"/>
                  </cols>
                  <sheetData>
                    $sheetRows
                  </sheetData>
                </worksheet>
            """.trimIndent()

            val contentTypes = """
                <?xml version="1.0" encoding="UTF-8" standalone="yes"?>
                <Types xmlns="http://schemas.openxmlformats.org/package/2006/content-types">
                  <Default Extension="rels" ContentType="application/vnd.openxmlformats-package.relationships+xml"/>
                  <Default Extension="xml" ContentType="application/xml"/>
                  <Override PartName="/xl/workbook.xml" ContentType="application/vnd.openxmlformats-officedocument.spreadsheetml.sheet.main+xml"/>
                  <Override PartName="/xl/worksheets/sheet1.xml" ContentType="application/vnd.openxmlformats-officedocument.spreadsheetml.worksheet+xml"/>
                </Types>
            """.trimIndent()

            val rootRels = """
                <?xml version="1.0" encoding="UTF-8" standalone="yes"?>
                <Relationships xmlns="http://schemas.openxmlformats.org/package/2006/relationships">
                  <Relationship Id="rId1" Type="http://schemas.openxmlformats.org/officeDocument/2006/relationships/officeDocument" Target="xl/workbook.xml"/>
                </Relationships>
            """.trimIndent()

            val workbookXml = """
                <?xml version="1.0" encoding="UTF-8" standalone="yes"?>
                <workbook xmlns="http://schemas.openxmlformats.org/spreadsheetml/2006/main"
                          xmlns:r="http://schemas.openxmlformats.org/officeDocument/2006/relationships">
                  <sheets>
                    <sheet name="Transaksi" sheetId="1" r:id="rId1"/>
                  </sheets>
                </workbook>
            """.trimIndent()

            val workbookRels = """
                <?xml version="1.0" encoding="UTF-8" standalone="yes"?>
                <Relationships xmlns="http://schemas.openxmlformats.org/package/2006/relationships">
                  <Relationship Id="rId1" Type="http://schemas.openxmlformats.org/officeDocument/2006/relationships/worksheet" Target="worksheets/sheet1.xml"/>
                </Relationships>
            """.trimIndent()

            ZipOutputStream(out).use { zip ->
                fun putEntry(name: String, content: String) {
                    zip.putNextEntry(ZipEntry(name))
                    zip.write(content.toByteArray(Charsets.UTF_8))
                    zip.closeEntry()
                }
                putEntry("[Content_Types].xml", contentTypes)
                putEntry("_rels/.rels", rootRels)
                putEntry("xl/workbook.xml", workbookXml)
                putEntry("xl/_rels/workbook.xml.rels", workbookRels)
                putEntry("xl/worksheets/sheet1.xml", sheetXml)
            }
            true
        } catch (_: Exception) {
            false
        }
    }

    private fun rowXml(rowNum: Int, cells: List<String>): String =
        "<row r=\"$rowNum\">${cells.joinToString("")}</row>"

    private fun cellStringXml(value: String): String =
        "<c t=\"inlineStr\"><is><t>${escapeXml(value)}</t></is></c>"

    private fun cellNumberXml(value: Double): String {
        val safe = if (value.isFinite()) value else 0.0
        val text = if (safe % 1.0 == 0.0) safe.toLong().toString() else safe.toString()
        return "<c><v>$text</v></c>"
    }

    private fun escapeXml(s: String): String = buildString(s.length) {
        for (ch in s) {
            when (ch) {
                '&' -> append("&amp;")
                '<' -> append("&lt;")
                '>' -> append("&gt;")
                '"' -> append("&quot;")
                '\'' -> append("&apos;")
                else -> if (ch.code >= 0x20 || ch == '\t' || ch == '\n' || ch == '\r') append(ch)
            }
        }
    }
}
