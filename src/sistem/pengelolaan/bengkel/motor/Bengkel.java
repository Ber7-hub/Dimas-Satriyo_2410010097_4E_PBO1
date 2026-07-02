import java.util.ArrayList;

// Class Bengkel - controller utama yang menyimpan data master & riwayat transaksi
public class Bengkel {
    // Atribut
    private String namaBengkel;
    private ArrayList<JenisServis> daftarJenisServis;
    private ArrayList<SparePart> daftarSparePart;
    private ArrayList<Transaksi> riwayatTransaksi;

    // Constructor
    public Bengkel(String namaBengkel) {
        this.namaBengkel = namaBengkel;
        this.daftarJenisServis = new ArrayList<>();
        this.daftarSparePart = new ArrayList<>();
        this.riwayatTransaksi = new ArrayList<>();
    }

    // Accessor
    public String getNamaBengkel() {
        return namaBengkel;
    }

    public ArrayList<JenisServis> getDaftarJenisServis() {
        return daftarJenisServis;
    }

    public ArrayList<SparePart> getDaftarSparePart() {
        return daftarSparePart;
    }

    public ArrayList<Transaksi> getRiwayatTransaksi() {
        return riwayatTransaksi;
    }

    // Method untuk menambahkan data master
    public void tambahJenisServis(JenisServis servis) {
        daftarJenisServis.add(servis);
    }

    public void tambahSparePart(SparePart part) {
        daftarSparePart.add(part);
    }

    public void tambahTransaksi(Transaksi transaksi) {
        riwayatTransaksi.add(transaksi);
    }

    // Menampilkan daftar jenis servis (perulangan)
    public void tampilkanDaftarServis() {
        System.out.println("Daftar Jenis Servis:");
        for (int i = 0; i < daftarJenisServis.size(); i++) {
            System.out.println((i + 1) + ". " + daftarJenisServis.get(i));
        }
    }

    // Menampilkan daftar sparepart (perulangan)
    public void tampilkanDaftarSparePart() {
        System.out.println("Daftar Sparepart:");
        for (int i = 0; i < daftarSparePart.size(); i++) {
            System.out.println((i + 1) + ". " + daftarSparePart.get(i));
        }
    }

    // Mencari kendaraan berdasarkan no polisi dalam riwayat transaksi (seleksi + perulangan)
    public Transaksi cariTransaksiByNoPolisi(String noPolisi) {
        for (Transaksi t : riwayatTransaksi) {
            if (t.getKendaraan().getNoPolisi().equalsIgnoreCase(noPolisi)) {
                return t;
            }
        }
        return null; // tidak ditemukan
    }

    // Menampilkan seluruh riwayat transaksi (perulangan)
    public void tampilkanRiwayat() {
        if (riwayatTransaksi.isEmpty()) {
            System.out.println("Belum ada transaksi.");
            return;
        }
        for (Transaksi t : riwayatTransaksi) {
            System.out.println(t.cetakStruk());
        }
    }

    // Total pemasukan bengkel dari semua transaksi (perulangan)
    public double totalPemasukan() {
        double total = 0;
        for (Transaksi t : riwayatTransaksi) {
            total += t.hitungTotalKeseluruhan();
        }
        return total;
    }
}
