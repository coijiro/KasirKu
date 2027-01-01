<div align="center">
​<img src="app/src/main/res/mipmap-xxxhdpi/ic_launcher.png" width="120" height="120" alt="KasirCore logo" />
​<h1><strong>KasirCore</strong></h1>

**English** · [Bahasa Indonesia](README.id.md)

**A simple, fast, and reliable offline-first Android point-of-sale (POS) app for managing daily sales, transactions, and receipts.**

Ring up sales, scan barcodes, generate dynamic QRIS codes, and print receipts straight from your phone—all stored locally on your device.






<br>

[Description](#description) · [Features](#features)

</div>

---

## Description

**KasirCore** (`id.kasirku`) is an offline-first Android point-of-sale app built with Kotlin and Jetpack Compose for everyday shop and small-business transactions. Products, sales history, and store settings stay right on your device using Room Database and DataStore Preferences—no internet connection required to run checkout.

The app is organized around five main tabs (**POS**, **Products**, **History**, **Reports**, and **Profile**) so daily selling, stock tracking, reporting, and receipt customization stay quick and easy to reach.

## Features

- **Point of Sale (POS) & Checkout**
  - Fast cart flow with per-item and cart-level discounts, automatic subtotal/total/change calculation, and quick cash amount presets.
  - Built-in **barcode scanner** to add products straight to the cart or speed up SKU entry.
  - Supports **Cash**, **QRIS**, and **Bank Transfer** (with configurable bank details and logos).
- **Dynamic QRIS & EMVCo Support**
  - Import your static QRIS image and automatically extract merchant details (**name**, **city**, and **NMID**).
  - Generate **dynamic QRIS** codes with the exact transaction amount baked in using EMVCo TLV and CRC16-CCITT.
- **Products & Stock Management**
  - Manage product names, SKUs, categories, cost prices, selling prices, and product photos (camera capture or gallery).
  - Choose between unlimited or tracked stock—inventory deducts automatically on sale and restores if a transaction is deleted.
- **Thermal Receipts, Printing & Export**
  - Print receipts directly via **Android PrintManager** (`58 mm` thermal width default, customizable header/footer notes, SKU toggle, and auto-cut option).
  - Save or share receipts as **PNG** or **PDF**.
  - Add your store logo with built-in **background removal** and grayscale mode, plus optional **Code 39 barcode** or **QR code** at the bottom.
- **History, Reports & Excel Export**
  - Review past invoices in **History** with one-tap receipt view, reprint, or export.
  - View sales summaries in **Reports** by period: **Today**, **Last 7 Days**, **Last 30 Days**, or **All Time**.
  - Export transaction logs directly to **XLSX** (Excel).
- **Offline-First & Backup**
  - Local storage powered by **Room Database** and **DataStore Preferences**.
  - Full **JSON Backup & Restore** covering products, transactions, store profile, and embedded images.
- **Language & Multi-Currency**
  - Switch between **English** and **Bahasa Indonesia** inside the app.
  - Supports **5 currencies**: **IDR**, **USD**, **SGD**, **MYR**, and **EUR**.
