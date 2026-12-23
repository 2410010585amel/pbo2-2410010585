# P12 - Integrasi GUI dan Database dengan DAO

## Jawaban Eksperimen Praktikum 6

1. **Menambahkan satu buku, menutup aplikasi, lalu menjalankan lagi:**
   Ketika saya menambahkan buku baru berjudul *Alsak* lalu menutup aplikasi dan membukanya kembali, data buku tersebut tetap tersimpan dan masih muncul di dalam tabel. Hal ini berbeda dengan aplikasi pada Pertemuan 10 (`BukuDaoMemori`) di mana data hanya tersimpan sementara di memori dan akan hilang saat aplikasi ditutup, sedangkan pada Pertemuan 12 data disimpan secara permanen di database MySQL.

2. **Memilih buku `PBO-001` lalu klik Hapus:**
   Buku `PBO-001` tidak dapat dihapus dan muncul pesan kesalahan bahwa buku sudah memiliki riwayat peminjaman. Hal ini disebabkan oleh constraint *foreign key* pada tabel `peminjaman` yang masih menggunakan `id` buku tersebut, dan pesan kesalahannya berasal dari penanganan `SQLIntegrityConstraintViolationException` di method `hapus()` pada kelas `BukuDaoJdbc.java` yang ditampilkan oleh `BukuController.java`.

3. **Mematikan layanan MySQL lalu menekan tombol Cari:**
   Muncul kotak dialog pesan kesalahan *"Data buku gagal dibaca."* beserta detail penyebab kegagalan koneksi, namun aplikasi tidak berhenti secara tiba-tiba (*crash*).

4. **Mengubah judul buku `GIT-001` melalui database lalu klik Cari di aplikasi:**
   Judul buku `GIT-001` pada tabel di aplikasi langsung berubah menjadi *Pro Git Edisi 2*. Hal ini terjadi karena tombol **Cari** memanggil method `muatData()` yang menjalankan query `SELECT` langsung ke database MySQL untuk mengambil data terbaru.

5. **Mengganti kembali `new BukuDaoJdbc()` menjadi `BukuDaoMemori.denganContoh()` saat MySQL mati:**
   Aplikasi tetap dapat berjalan normal dan menampilkan daftar buku contoh meskipun layanan MySQL dalam keadaan mati, karena `BukuDaoMemori` membaca data dari `List` di memori lokal tanpa memerlukan koneksi ke database.

## Deklarasi Penggunaan AI

* **Alat yang digunakan:** Gemini
* **Keperluan:** Membantu memahami alur materi pada modul praktikum dan memeriksa apabila terjadi error selama proses pengerjaan kode.
