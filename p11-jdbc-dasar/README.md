# P11 - Akses Database dengan JDBC

## 1. Tangkapan Layar Keluaran `CrudAnggotaKonsol`

![Keluaran CrudAnggotaKonsol]([output-crud-anggota.jpg](https://github.com/2410010585amel/pbo2-2410010585/blob/main/p11-docs/output-crud-anggota.jpg))

### Penjelasan Tambahan Latihan Mandiri (Hapus NPM `2410010001`)
Ketika mencoba menghapus anggota dengan NPM `2410010001` (Siti Rahmah), MySQL menolaknya dengan error `SQLIntegrityConstraintViolationException: Cannot delete or update a parent row: a foreign key constraint fails`. Hal ini terjadi karena data anggota tersebut masih direferensikan oleh kolom `anggota_id` pada tabel `peminjaman` yang memiliki constraint `FOREIGN KEY` (`fk_peminjaman_anggota`), sehingga database mencegah penghapusan data induk demi menjaga integritas relasi data.

## 2. Jawaban Eksperimen Praktikum 6

1. Saat layanan MySQL dimatikan, program gagal terhubung ke database dan memunculkan pesan `Koneksi gagal: Communications link failure` karena aplikasi Java tidak bisa menjangkau server MySQL di port 3306 yang sedang berhenti.
2. Ketika file `config.properties` diubah namanya menjadi `config.txt`, program langsung mengalami error `java.lang.IllegalStateException: File config.properties tidak ditemukan` yang muncul dari method `bacaKonfigurasi()` di dalam kelas `KoneksiDatabase` karena file konfigurasi yang dicari tidak ada.
3. Saat kode buku pada method `tambah` diubah menjadi `PBO-001`, perintah `INSERT` ditolak oleh MySQL dengan error `SQLIntegrityConstraintViolationException: Duplicate entry 'PBO-001' for key 'kode'` karena kolom `kode` pada tabel `buku` memakai constraint `UNIQUE` sehingga data kode buku tidak boleh ada yang sama.
4. Jika baris `ps.setString(1, "%" + kata + "%");` di method `cariJudul` dihapus, program memunculkan error `SQLException: No value specified for parameter 1` saat menjalankan query karena ada tanda tanya (`?`) di perintah SQL tetapi nilainya belum diisi sebelum dieksekusi.

## 3. Deklarasi Penggunaan AI

* **Alat yang dipakai:** Gemini.
* **Keperluan:** Membantu menyesuaikan langkah penyiapan database dari Laragon ke XAMPP di macOS, mengecek struktur kode kelas `CrudAnggotaKonsol` sesuai ketentuan modul, serta membantu menyusun dokumentasi laporan pada file `README.md`.
