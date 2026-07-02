// Class SparePart - merepresentasikan satu jenis spare part di bengkel
public class SparePart {
    // Atribut
    private String namaPart;
    private double harga;
    private int stok;

    // Constructor
    public SparePart(String namaPart, double harga, int stok) {
        this.namaPart = namaPart;
        this.harga = harga;
        this.stok = stok;
    }

    // Accessor
    public String getNamaPart() {
        return namaPart;
    }

    public double getHarga() {
        return harga;
    }

    public int getStok() {
        return stok;
    }

    // Mutator
    public void setHarga(double harga) {
        this.harga = harga;
    }

    public void setStok(int stok) {
        this.stok = stok;
    }

    // Mengurangi stok saat dipakai dalam transaksi
    public void kurangiStok(int jumlah) {
        this.stok -= jumlah;
    }

    @Override
    public String toString() {
        return namaPart + " - Rp" + String.format("%,.0f", harga) + " (Stok: " + stok + ")";
    }
}
