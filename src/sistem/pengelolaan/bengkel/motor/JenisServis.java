// Class JenisServis - merepresentasikan satu jenis layanan servis di bengkel
public class JenisServis {
    // Atribut
    private String namaServis;
    private double biayaJasa;

    // Constructor
    public JenisServis(String namaServis, double biayaJasa) {
        this.namaServis = namaServis;
        this.biayaJasa = biayaJasa;
    }

    // Accessor
    public String getNamaServis() {
        return namaServis;
    }

    public double getBiayaJasa() {
        return biayaJasa;
    }

    // Mutator
    public void setBiayaJasa(double biayaJasa) {
        this.biayaJasa = biayaJasa;
    }

    @Override
    public String toString() {
        return namaServis + " - Rp" + String.format("%,.0f", biayaJasa);
    }
}
