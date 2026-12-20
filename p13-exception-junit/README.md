# Pertemuan 13 — Exception Handling dan Unit Test (`p13-exception-junit`)

Proyek latihan PBO 2 (JDK 21, Maven, JUnit) pada paket `id.ac.uniska.pbo2.siperpus` yang mencakup validasi form (`Validator`), custom exception (`AturanPeminjamanException`), logika layanan (`PeminjamanService` termasuk `perpanjang`), serta unit test[span_4](start_span)[span_4](end_span)[span_5](start_span)[span_5](end_span)[span_6](start_span)[span_6](end_span)[span_7](start_span)[span_7](end_span)[span_8](start_span)[span_8](end_span)[span_9](start_span)[span_9](end_span)[span_10](start_span)[span_10](end_span).


## Bukti Pengujian
Total pengujian yang dijalankan: **33 test lulus** (`Failures: 0, Errors: 0, Skipped: 0`, `BUILD SUCCESS`)[span_28](start_span)[span_28](end_span)[span_29](start_span)[span_29](end_span).

![Hasil 33 Unit Test Lulus](docs13/test-results-33-passed.png)[span_30](start_span)[span_30](end_span)

![Output Maven Surefire Test](docs13/output-test-maven-surefire.png)[span_31](start_span)[span_31](end_span)

## Catatan Hasil Eksperimen Praktikum 6
1. **Ubah `DENDA_PER_HARI` jadi 2000**
   - Test gagal: `kembaliTerlambatDikenaiDenda` dan `hitungDendaSesuaiHariTerlambat` (kasus telat 1 dan 5 hari).
   - Pesannya: nilai denda tidak sesuai harapan (lebih besar karena tarif berubah dari 1000 menjadi 2000).
2. **Hapus `Math.max(0, ...)` di `hitungDenda`**
   - Test gagal: `hitungDendaSesuaiHariTerlambat` (kasus -2 hari).
   - Pesannya: denda menjadi minus (-2000), padahal seharusnya 0.
3. **Komentari cek `sudahKembali()` di `kembalikan`**
   - Test gagal: `kembalikanDuaKaliDitolak`.
   - Pesannya: tidak melempar `AturanPeminjamanException` saat pengembalian dilakukan dua kali.
4. **Hapus `@BeforeEach` di `PeminjamanServiceTest`**
   - Hasil: error (`NullPointerException`) pada test yang memakai data awal.
   - Pesannya: objek belum sempat disiapkan sebelum tiap test berjalan.

## Catatan Jawaban Refleksi
- **Custom exception (`checked` vs `unchecked`)**: `AturanPeminjamanException` dibuat *checked* agar aturan bisnis wajib ditangani pemanggil, sedangkan error akses data/database lebih cocok *unchecked* karena tidak praktis ditangani satu per satu di tiap pemanggilan.
- **Pesan pengguna vs log**: pesan pengguna dibuat singkat dan ramah tanpa detail teknis, sementara log menyimpan konteks teknis untuk pelacakan.
- **Unit test tanpa MySQL**: pengujian lebih cepat, stabil, dan tidak bergantung pada koneksi atau isi database eksternal.
- **Manfaat test lebih dulu (`perpanjang`)**: aturan menjadi jelas sejak awal dan perubahan kode bisa langsung diverifikasi tanpa mengubah test.

## Deklarasi Penggunaan AI
Selama pengerjaan tugas ini, saya menggunakan asisten AI (Gemini) untuk membantu memahami materi modul, merapikan penjelasan, dan mengecek penyebab error kompilasi/pengujian. Seluruh penyesuaian kode, verifikasi hasil test, serta pengecekan akhir tetap saya lakukan sendiri.
