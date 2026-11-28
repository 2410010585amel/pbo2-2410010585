# P10 - Class Diagram dan Struktur Proyek MVC (SiPerpus)

- **Nama:** Fadliatul Amaliyah
- **NPM:** 2410010585
- **Kelas:** 5C Reguler Banjarmasin
- **Mata Kuliah:** Pemrograman Berbasis Objek 2 (TIF1508)

---

## Jawaban Eksperimen Praktikum 6

### 1. Mengganti `BukuDaoMemori.denganContoh()` menjadi `new BukuDaoMemori()` di `AplikasiBuku`
- **Yang tampil saat aplikasi dibuka:** Jendela *SiPerpus: Data Buku* terbuka dengan tabel kosong (tidak ada data buku) dan label status di bawah menampilkan `"Menampilkan 0 buku"`.
- **Kelas yang perlu diubah:** Hanya kelas `AplikasiBuku` saja. Kelas `PanelBuku`, `DialogBuku`, `BukuController`, dan `BukuTableModel` tidak perlu diubah karena sudah terpisah melalui interface `BukuDao`.

### 2. Menambahkan buku berkode `PBO-001`
- **Hasil pengamatan:** Muncul dialog pesan kesalahan `"Kode PBO-001 sudah dipakai buku lain."`. Setelah pesan kesalahan ditutup, dialog **Tambah Buku** muncul kembali dengan seluruh data isian sebelumnya masih terisi utuh (kode, judul, penulis, tahun terbit, dan stok tidak hilang), sehingga pengguna tidak perlu mengetik ulang seluruh data.

### 3. Memindahkan pemanggilan `dao.hapus` ke dalam `PanelBuku`
- **Kelas yang harus diimpor:** `BukuDao` (serta `BukuDaoMemori` jika menginstansiasi objeknya langsung).
- **Mengapa melanggar pola MVC:** Dalam pola MVC, `PanelBuku` berperan sebagai **View** yang hanya bertugas menyusun antarmuka dan menampilkan data. View tidak boleh memanggil DAO atau mengelola logika data secara langsung; tugas tersebut merupakan tanggung jawab **Controller (`BukuController`)**.

### 4. Menambahkan method `List<Buku> stokHabis();` pada interface `BukuDao`
- **Kelas yang langsung gagal dikompilasi:** `BukuDaoMemori`.
- **Mengapa:** Karena `BukuDaoMemori` mengimplementasikan interface `BukuDao` (`implements BukuDao`), sehingga wajib mengimplementasikan seluruh method yang ada pada kontrak interface tersebut.

### 5. Menambahkan tombol `Cetak` ke `tombolPanel` pada `PanelBuku` tanpa event
- **Kelas yang perlu diubah:** `PanelBuku` (untuk menambahkan method getter `getCetakButton()`) dan **`BukuController`** (untuk memasang `ActionListener` dan logika aksi saat tombol diklik).
- **Mengapa bukan `PanelBuku`:** Karena `PanelBuku` merupakan lapisan **View** yang hanya menyediakan komponen tampilan, sedangkan penanganan aksi pengguna dan pemrosesan data merupakan tanggung jawab **Controller (`BukuController`)**.

---

## Deklarasi Penggunaan AI

- **Alat yang dipakai:** Gemini.
- **Keperluan:** Digunakan untuk membantu memahami modul praktikum dan membantu memeriksa kesalahan deklarasi `package`/`import` dan tata letak layout.
