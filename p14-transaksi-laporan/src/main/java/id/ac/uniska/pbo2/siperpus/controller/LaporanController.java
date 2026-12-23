package id.ac.uniska.pbo2.siperpus.controller;

import id.ac.uniska.pbo2.siperpus.dao.DataAksesException;
import id.ac.uniska.pbo2.siperpus.dao.LaporanDao;
import id.ac.uniska.pbo2.siperpus.model.BarisLaporan;
import id.ac.uniska.pbo2.siperpus.model.RekapBuku;
import id.ac.uniska.pbo2.siperpus.model.StatusPeminjaman;
import id.ac.uniska.pbo2.siperpus.util.Format;
import id.ac.uniska.pbo2.siperpus.view.PanelLaporan;
import java.awt.print.PrinterException;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.text.MessageFormat;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import javax.swing.JFileChooser;
import javax.swing.JTable;
import javax.swing.table.TableModel;

public class LaporanController {

    private final LaporanDao laporanDao;
    private final PanelLaporan view;

    public LaporanController(LaporanDao laporanDao, PanelLaporan view) {
        this.laporanDao = laporanDao;
        this.view = view;

        LocalDate hariIni = LocalDate.now();
        view.setRentangTanggal(Format.tanggal(hariIni.withDayOfMonth(1)), Format.tanggal(hariIni));

        view.getTampilkanButton().addActionListener(e -> segarkan());
        view.getEksporButton().addActionListener(e -> eksporCsv());
        view.getCetakButton().addActionListener(e -> cetak());
    }

    public void segarkan() {
        LocalDate dari = bacaTanggal(view.getDari(), "Tanggal dari");
        if (dari == null) {
            return;
        }
        LocalDate sampai = bacaTanggal(view.getSampai(), "Tanggal sampai");
        if (sampai == null) {
            return;
        }
        if (dari.isAfter(sampai)) {
            view.tampilkanPeringatan("Tanggal dari tidak boleh melebihi tanggal sampai.");
            return;
        }

        try {
            StatusPeminjaman status = view.getStatusTerpilih();
            List<BarisLaporan> daftar = laporanDao.peminjaman(dari, sampai, status, LocalDate.now());
            List<RekapBuku> rekap = laporanDao.rekapBuku(dari, sampai);

            view.tampilkanDaftarPeminjaman(daftar);
            view.tampilkanRekapBuku(rekap);

            long totalDenda = daftar.stream().mapToLong(BarisLaporan::denda).sum();
            view.setRingkasan(daftar.size() + " transaksi | Total denda: " + Format.rupiah(totalDenda));
        } catch (DataAksesException e) {
            String detail = e.getCause() == null ? "" : "\n\nDetail: " + e.getCause().getMessage();
            view.tampilkanKesalahan(e.getMessage() + detail);
        }
    }

    private void eksporCsv() {
        JTable tabel = view.getTabelAktif();
        TableModel model = tabel.getModel();
        if (model.getRowCount() == 0) {
            view.tampilkanPeringatan("Tidak ada data untuk diekspor.");
            return;
        }

        JFileChooser pemilih = new JFileChooser();
        pemilih.setSelectedFile(new File("laporan.csv"));
        if (pemilih.showSaveDialog(view) != JFileChooser.APPROVE_OPTION) {
            return;
        }

        File file = pemilih.getSelectedFile();
        try (BufferedWriter penulis = Files.newBufferedWriter(file.toPath(), StandardCharsets.UTF_8)) {
            // Header kolom
            for (int k = 0; k < model.getColumnCount(); k++) {
                if (k > 0) {
                    penulis.write(',');
                }
                penulis.write(formatCsv(model.getColumnName(k)));
            }
            penulis.newLine();

            // Isi baris
            for (int b = 0; b < model.getRowCount(); b++) {
                for (int k = 0; k < model.getColumnCount(); k++) {
                    if (k > 0) {
                        penulis.write(',');
                    }
                    Object nilai = model.getValueAt(b, k);
                    penulis.write(formatCsv(nilai == null ? "" : nilai.toString()));
                }
                penulis.newLine();
            }
            view.tampilkanInfo("Laporan berhasil diekspor ke:\n" + file.getAbsolutePath());
        } catch (IOException e) {
            view.tampilkanKesalahan("Gagal mengekspor CSV: " + e.getMessage());
        }
    }

    private void cetak() {
        JTable tabel = view.getTabelAktif();
        if (tabel.getRowCount() == 0) {
            view.tampilkanPeringatan("Tidak ada data untuk dicetak.");
            return;
        }
        try {
            MessageFormat header = new MessageFormat(view.getJudulTabAktif());
            MessageFormat footer = new MessageFormat("Halaman {0}");
            tabel.print(JTable.PrintMode.FIT_WIDTH, header, footer);
        } catch (PrinterException e) {
            view.tampilkanKesalahan("Gagal mencetak laporan: " + e.getMessage());
        }
    }

    private LocalDate bacaTanggal(String teks, String namaIsian) {
        try {
            return Format.parseTanggal(teks);
        } catch (DateTimeParseException e) {
            view.tampilkanPeringatan(namaIsian + " harus berformat dd/mm/yyyy, contoh 01/12/2026.");
            return null;
        }
    }

    private static String formatCsv(String teks) {
        if (teks.contains(",") || teks.contains("\"") || teks.contains("\n")) {
            return "\"" + teks.replace("\"", "\"\"") + "\"";
        }
        return teks;
    }
}
