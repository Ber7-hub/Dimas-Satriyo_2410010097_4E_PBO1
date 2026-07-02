import java.util.ArrayList;

// Class Transaksi - menyimpan satu transaksi servis kendaraan
public class Transaksi {
    // Atribut
    private Kendaraan kendaraan;
    private ArrayList<JenisServis> daftarServis;
    private ArrayList<SparePart> daftarSparePart;
    private ArrayList<Integer> jumlahSparePart; // jumlah tiap sparepart yang dibeli
    private String tanggal;

    // Constructor
    public Transaksi(Kendaraan kendaraan, String tanggal) {
        this.kendaraan = kendaraan;
        this.tanggal = tanggal;
        this.daftarServis = new ArrayList<>();
        this.daftarSparePart = new ArrayList<>();
        this.jumlahSparePart = new ArrayList<>();
    }

    // Accessor
    public Kendaraan getKendaraan() {
        return kendaraan;
    }

    public String getTanggal() {
        return tanggal;
    }

    public ArrayList<JenisServis> getDaftarServis() {
        return daftarServis;
    }

    public ArrayList<SparePart> getDaftarSparePart() {
        return daftarSparePart;
    }

    // Menambahkan servis ke transaksi
    public void tambahServis(JenisServis servis) {
        daftarServis.add(servis);
    }

    // Menambahkan sparepart ke transaksi, dengan error handling stok
    public void tambahSparePart(SparePart part, int jumlah) throws StokTidakCukupException {
        if (jumlah <= 0) {
            throw new IllegalArgumentException("Jumlah sparepart harus lebih dari 0");
        }
        if (part.getStok() < jumlah) {
            throw new StokTidakCukupException(
                "Stok " + part.getNamaPart() + " tidak cukup! Sisa stok: " + part.getStok());
        }
        daftarSparePart.add(part);
        jumlahSparePart.add(jumlah);
        part.kurangiStok(jumlah);
    }

    // Menghitung total biaya servis (Polymorphism dari hitungBiayaJasaTambahan)
    public double hitungTotalServis() {
        double total = 0;
        for (JenisServis servis : daftarServis) {
            total += servis.getBiayaJasa();
        }
        // tambahkan biaya jasa tambahan tergantung jenis kendaraan
        total += kendaraan.hitungBiayaJasaTambahan();
        return total;
    }

    // Menghitung total biaya sparepart
    public double hitungTotalSparePart() {
        double total = 0;
        for (int i = 0; i < daftarSparePart.size(); i++) {
            total += daftarSparePart.get(i).getHarga() * jumlahSparePart.get(i);
        }
        return total;
    }

    // Menghitung total keseluruhan
    public double hitungTotalKeseluruhan() {
        return hitungTotalServis() + hitungTotalSparePart();
    }

    // Menampilkan struk/rincian transaksi
    public String cetakStruk() {
        StringBuilder sb = new StringBuilder();
        sb.append("===== STRUK SERVIS BENGKEL =====\n");
        sb.append("Tanggal      : ").append(tanggal).append("\n");
        sb.append(kendaraan.getInfoDasar()).append("\n");
        sb.append("---------------------------------\n");
        sb.append("Daftar Servis:\n");
        if (daftarServis.isEmpty()) {
            sb.append("  (tidak ada servis dipilih)\n");
        } else {
            for (JenisServis servis : daftarServis) {
                sb.append("  - ").append(servis.toString()).append("\n");
            }
        }
        sb.append(String.format("  Biaya jasa tambahan (%s): Rp%,.0f\n",
                kendaraan.getJenisKendaraan(), kendaraan.hitungBiayaJasaTambahan()));
        sb.append("---------------------------------\n");
        sb.append("Daftar Sparepart:\n");
        if (daftarSparePart.isEmpty()) {
            sb.append("  (tidak ada sparepart dibeli)\n");
        } else {
            for (int i = 0; i < daftarSparePart.size(); i++) {
                SparePart part = daftarSparePart.get(i);
                int jumlah = jumlahSparePart.get(i);
                double subtotal = part.getHarga() * jumlah;
                sb.append(String.format("  - %s x%d = Rp%,.0f\n", part.getNamaPart(), jumlah, subtotal));
            }
        }
        sb.append("---------------------------------\n");
        sb.append(String.format("Total Biaya Servis   : Rp%,.0f\n", hitungTotalServis()));
        sb.append(String.format("Total Biaya Sparepart: Rp%,.0f\n", hitungTotalSparePart()));
        sb.append(String.format("TOTAL BAYAR          : Rp%,.0f\n", hitungTotalKeseluruhan()));
        sb.append("=================================\n");
        return sb.toString();
    }
}
