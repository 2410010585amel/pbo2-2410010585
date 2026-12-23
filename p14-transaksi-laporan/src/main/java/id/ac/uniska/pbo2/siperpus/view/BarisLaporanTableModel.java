package id.ac.uniska.pbo2.siperpus.view;

import id.ac.uniska.pbo2.siperpus.model.BarisLaporan;
import id.ac.uniska.pbo2.siperpus.util.Format;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class BarisLaporanTableModel extends AbstractTableModel {

    private static final String[] KOLOM = {
        "ID", "NPM", "Nama Anggota", "Kode", "Judul Buku",
        "Tgl Pinjam", "Jatuh Tempo", "Tgl Kembali", "Denda"
    };

    private List<BarisLaporan> data = new ArrayList<>();

    public void setData(List<BarisLaporan> data) {
        this.data = new ArrayList<>(data);
        fireTableDataChanged();
    }

    public BarisLaporan getBaris(int indeks) {
        return data.get(indeks);
    }

    @Override
    public int getRowCount() {
        return data.size();
    }

    @Override
    public int getColumnCount() {
        return KOLOM.length;
    }

    @Override
    public String getColumnName(int column) {
        return KOLOM[column];
    }

    @Override
    public Class<?> getColumnClass(int columnIndex) {
        return switch (columnIndex) {
            case 0 -> Integer.class;
            case 8 -> Long.class;
            default -> String.class;
        };
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        BarisLaporan b = data.get(rowIndex);
        return switch (columnIndex) {
            case 0 -> b.idPeminjaman();
            case 1 -> b.npm();
            case 2 -> b.namaAnggota();
            case 3 -> b.kodeBuku();
            case 4 -> b.judulBuku();
            case 5 -> b.tanggalPinjam() == null ? "" : Format.tanggal(b.tanggalPinjam());
            case 6 -> b.jatuhTempo() == null ? "" : Format.tanggal(b.jatuhTempo());
            case 7 -> b.tanggalKembali() == null ? "" : Format.tanggal(b.tanggalKembali());
            case 8 -> b.denda();
            default -> "";
        };
    }
}
