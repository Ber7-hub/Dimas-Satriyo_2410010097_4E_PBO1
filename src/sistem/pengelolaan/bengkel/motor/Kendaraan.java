// Class abstract Kendaraan - induk dari Motor dan Mobil
public abstract class Kendaraan {
    // Atribut (private -> encapsulation)
    private String noPolisi;
    private String namaPemilik;
    private String merk;
    private String tipe;

    // Constructor
    public Kendaraan(String noPolisi, String namaPemilik, String merk, String tipe) {
        this.noPolisi = noPolisi;
        this.namaPemilik = namaPemilik;
        this.merk = merk;
        this.tipe = tipe;
    }

    // Accessor (getter)
    public String getNoPolisi() {
        return noPolisi;
    }

    public String getNamaPemilik() {
        return namaPemilik;
    }

    public String getMerk() {
        return merk;
    }

    public String getTipe() {
        return tipe;
    }

    // Mutator (setter)
    public void setNamaPemilik(String namaPemilik) {
        this.namaPemilik = namaPemilik;
    }

    public void setTipe(String tipe) {
        this.tipe = tipe;
    }

    // Method abstract -> akan dioverride oleh subclass (Polymorphism)
    public abstract double hitungBiayaJasaTambahan();

    // Method untuk menampilkan jenis kendaraan, dioverride di subclass
    public abstract String getJenisKendaraan();

    // Method biasa, bisa dipakai semua subclass
    public String getInfoDasar() {
        return "No. Polisi   : " + noPolisi + "\n" +
               "Pemilik      : " + namaPemilik + "\n" +
               "Merk/Tipe    : " + merk + " " + tipe + "\n" +
               "Jenis        : " + getJenisKendaraan();
    }
}
