# Praktikum 14: Transaksi, Laporan, dan Uji Kegunaan

Proyek ini merupakan implementasi modul **Praktikum 14** (`p14-transaksi-laporan`) pada repository `pbo2-2410010585`, lengkap dengan penyelesaian **Tugas 1** dan **Tugas 2**.

---

## Jawaban Eksperimen Praktikum 6
1. **Perbandingan `IS NULL` vs `= NULL`:** Laporan peminjaman tidak menampilkan isi (kosong) dan muncul pemberitahuan bahwa laporan tidak bisa dibaca.
2. **Batas Peminjaman Anggota:** Muncul peringatan bahwa Siti Rahmah telah meminjam buku sebanyak 3 kali (mencapai batas maksimal peminjaman).
3. **Alasan Stok Buku Berubah:** Setiap kali transaksi peminjaman berhasil disimpan atau buku dikembalikan, stok buku otomatis diperbarui di dalam satu transaksi database agar data ketersediaan buku tetap akurat dan konsisten.

---

## Jawaban Eksperimen Tugas 2
1. **Filter Tanggal `01/09/2026` – `30/09/2026` dengan Status `Terlambat`:**
   Tidak ada hasil yang keluar pada rentang tanggal tersebut. Hasil pencarian status *Terlambat* dapat berbeda jika dijalankan pada hari lain karena acuan perbandingan jatuh tempo menggunakan tanggal hari ini (`LocalDate.now()`).

2. **Ekspor CSV dan Penjumlahan dengan `SUM` di Excel:**
   **Bisa.** Kolom `Denda` diekspor sebagai angka murni tanpa teks `"Rp"`, sehingga dapat langsung dijumlahkan menggunakan rumus `=SUM(I2:I4)` di Excel (setelah kolom CSV dipisahkan menggunakan fitur *Text to Columns* jika pengaturan wilayah Excel menggunakan pemisah titik koma).

   ![Hasil Rumus SUM di Excel](../p14-docs/eksperimen-excel-sum.png)

3. **Cetak Laporan ke PDF:**
   **Bisa.** Karena praktikum dikerjakan di macOS (tidak tersedia *Microsoft Print to PDF*), pencetakan dilakukan menggunakan printer virtual dengan opsi `Print To File` lalu disimpan sebagai file `laporan.pdf`. Pada file PDF yang dihasilkan, judul (header) tampil sesuai tab yang aktif (`Daftar Peminjaman`) dan nomor halaman (footer) tampil dengan format `Halaman 1`.

   ![Hasil Cetak PDF di Preview](../p14-docs/eksperimen-cetak-pdf.png)

---

## Hasil Pengujian (Test Results)
Seluruh pengujian otomatis (unit test) berhasil lulus **100,00%** (40 test lulus tanpa ada *failure* maupun *error*, mencakup seluruh 39 test wajib).

![Hasil Test Results NetBeans](../p14-docs/test-results.png)

---

## Deklarasi Penggunaan AI
* **Alat yang dipakai:** Gemini (AI Assistant)
* **Keperluan:** Membantu memahami alur kode, menganalisis penyebab error (baik error kompilasi maupun kendala lingkungan macOS saat ekspor/cetak PDF), dan memperbaiki error selama pengerjaan praktikum ini.
