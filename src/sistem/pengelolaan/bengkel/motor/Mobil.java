// Mobil extends Kendaraan -> Inheritance
public class Mobil extends Kendaraan {
    // Atribut tambahan khusus Mobil
    private int jumlahSilinder;

    // Biaya jasa tambahan tetap untuk mobil (per servis)
    private static final double BIAYA_JASA_DASAR_MOBIL = 50000;

    public Mobil(String noPolisi, String namaPemilik, String merk, String tipe, int jumlahSilinder) {
        super(noPolisi, namaPemilik, merk, tipe);
        this.jumlahSilinder = jumlahSilinder;
    }

    // Accessor
    public int getJumlahSilinder() {
        return jumlahSilinder;
    }

    // Mutator
    public void setJumlahSilinder(int jumlahSilinder) {
        this.jumlahSilinder = jumlahSilinder;
    }

    // Override (Polymorphism)
    @Override
    public double hitungBiayaJasaTambahan() {
        // mobil dengan silinder lebih banyak (>4) butuh biaya jasa tambahan
        if (jumlahSilinder > 4) {
            return BIAYA_JASA_DASAR_MOBIL + 30000;
        }
        return BIAYA_JASA_DASAR_MOBIL;
    }

    @Override
    public String getJenisKendaraan() {
        return "Mobil (" + jumlahSilinder + " silinder)";
    }
}
