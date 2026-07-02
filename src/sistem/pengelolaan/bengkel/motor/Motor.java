// Motor extends Kendaraan -> Inheritance
public class Motor extends Kendaraan {
    // Atribut tambahan khusus Motor
    private int kapasitasMesin; // dalam cc

    // Biaya jasa tambahan tetap untuk motor (per servis)
    private static final double BIAYA_JASA_DASAR_MOTOR = 15000;

    public Motor(String noPolisi, String namaPemilik, String merk, String tipe, int kapasitasMesin) {
        super(noPolisi, namaPemilik, merk, tipe);
        this.kapasitasMesin = kapasitasMesin;
    }

    // Accessor
    public int getKapasitasMesin() {
        return kapasitasMesin;
    }

    // Mutator
    public void setKapasitasMesin(int kapasitasMesin) {
        this.kapasitasMesin = kapasitasMesin;
    }

    // Override (Polymorphism)
    @Override
    public double hitungBiayaJasaTambahan() {
        // motor dengan cc besar (>150cc) kena biaya jasa tambahan lebih mahal
        if (kapasitasMesin > 150) {
            return BIAYA_JASA_DASAR_MOTOR + 10000;
        }
        return BIAYA_JASA_DASAR_MOTOR;
    }

    @Override
    public String getJenisKendaraan() {
        return "Motor (" + kapasitasMesin + " cc)";
    }
}
