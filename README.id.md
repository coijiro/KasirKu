&lt;div align=&quot;center&quot;&gt;

&lt;img src=&quot;assets/kasircore-icon.png&quot; width=&quot;120&quot; height=&quot;120&quot; alt=&quot;Logo KasirCore&quot; /&gt;

&lt;h1&gt;&lt;strong&gt;KasirCore&lt;/strong&gt;&lt;/h1&gt;

[English](README.md) · **Bahasa Indonesia**

**Aplikasi kasir (POS) Android *offline-first* yang simpel, cepat, dan andal untuk mencatat penjualan harian, transaksi, dan struk.**

Input penjualan, scan barcode, buat QRIS dinamis, dan cetak struk langsung dari HP—semua data tersimpan lokal di perangkat.






<br>

[Deskripsi](#deskripsi) · [Fitur](#fitur)

&lt;/div&gt;

---

## Deskripsi

**KasirCore** (`id.kasirku`) adalah aplikasi kasir (POS) Android *offline-first* yang dibuat dengan Kotlin dan Jetpack Compose untuk membantu pencatatan transaksi toko dan usaha harian. Daftar produk, riwayat penjualan, dan profil toko disimpan langsung di perangkat lewat Room Database dan DataStore Preferences—tetap jalan lancar tanpa koneksi internet.

Tampilannya terbagi dalam lima tab utama (**POS**, **Produk**, **Riwayat**, **Laporan**, dan **Profil**) supaya proses jualan, kelola stok, cek laporan, dan atur struk terasa ringkas dan cepat.

## Fitur

- **Kasir (POS) & Transaksi**
  - Keranjang belanja cepat dengan diskon per item maupun diskon total, hitung subtotal/total/kembalian otomatis, serta tombol nominal uang cepat.
  - **Scanner barcode** bawaan untuk langsung memasukkan produk ke keranjang atau mengisi SKU barang.
  - Mendukung pembayaran **Cash / Tunai**, **QRIS**, dan **Transfer Bank** (lengkap dengan info rekening dan logo bank).
- **QRIS Dinamis & EMVCo**
  - Impor gambar QRIS statis dan baca info merchant secara otomatis (**nama**, **kota**, dan **NMID**).
  - Buat **QRIS dinamis** dengan nominal transaksi otomatis sesuai format EMVCo TLV dan CRC16-CCITT.
- **Manajemen Produk & Stok**
  - Kelola nama produk, SKU, kategori, harga modal, harga jual, dan foto produk (kamera langsung atau galeri).
  - Pilihan stok tanpa batas atau stok terpantau—stok otomatis berkurang saat terjual dan kembali jika transaksi dihapus.
- **Struk Thermal, Cetak & Simpan**
  - Cetak struk langsung lewat **Android PrintManager** (default lebar `58 mm`, catatan header/footer, opsi tampilkan SKU, dan *auto-cut*).
  - Simpan atau bagikan struk dalam format **PNG** maupun **PDF**.
  - Pasang logo toko dengan fitur **hapus background** otomatis dan mode grayscale, plus opsi **barcode Code 39** atau **QR code** di bagian bawah struk.
- **Riwayat, Laporan & Ekspor Excel**
  - Cek kembali nota lama di tab **Riwayat** untuk lihat detail, cetak ulang, atau simpan.
  - Pantau ringkasan penjualan di tab **Laporan** berdasarkan periode: **Hari Ini**, **7 Hari**, **30 Hari**, dan **Semua**.
  - Ekspor daftar transaksi ke format **XLSX** (Excel).
- **Offline-First & Backup**
  - Penyimpanan lokal menggunakan **Room Database** dan **DataStore Preferences**.
  - **Backup & Restore JSON** lengkap untuk produk, transaksi, profil toko, beserta gambar yang tersimpan.
- **Bahasa & Multi-Mata Uang**
  - Pilihan bahasa **Bahasa Indonesia** dan **English** langsung di dalam aplikasi.
  - Mendukung **5 mata uang**: **IDR**, **USD**, **SGD**, **MYR**, dan **EUR**.
