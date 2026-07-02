import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    static Scanner scanner = new Scanner(System.in);
    static Bengkel bengkel = new Bengkel("Bengkel Maju Jaya");

    public static void main(String[] args) {
        inisialisasiData();

        boolean berjalan = true;
        while (berjalan) {
            tampilkanMenu();
            int pilihan = bacaIntInput("Pilih menu: ");

            // Seleksi (switch-case)
            switch (pilihan) {
                case 1:
                    tambahTransaksiBaru();
                    break;
                case 2:
                    bengkel.tampilkanRiwayat();
                    break;
                case 3:
                    cariTransaksi();
                    break;
                case 4:
                    System.out.printf("Total pemasukan bengkel: Rp%,.0f%n", bengkel.totalPemasukan());
                    break;
                case 5:
                    bengkel.tampilkanDaftarSparePart();
                    break;
                case 0:
                    berjalan = false;
                    System.out.println("Terima kasih, sampai jumpa!");
                    break;
                default:
                    System.out.println("Pilihan tidak valid. Coba lagi.");
            }
            System.out.println();
        }
        scanner.close();
    }

    // Data awal untuk jenis servis dan sparepart
    static void inisialisasiData() {
        bengkel.tambahJenisServis(new JenisServis("Ganti Oli", 30000));
        bengkel.tambahJenisServis(new JenisServis("Tune Up", 50000));
        bengkel.tambahJenisServis(new JenisServis("Servis Rem", 40000));
        bengkel.tambahJenisServis(new JenisServis("Cuci Kendaraan", 20000));
        bengkel.tambahJenisServis(new JenisServis("Ganti Aki", 25000));

        bengkel.tambahSparePart(new SparePart("Oli Mesin", 45000, 20));
        bengkel.tambahSparePart(new SparePart("Kampas Rem", 60000, 15));
        bengkel.tambahSparePart(new SparePart("Busi", 25000, 30));
        bengkel.tambahSparePart(new SparePart("Aki", 350000, 5));
        bengkel.tambahSparePart(new SparePart("Filter Udara", 35000, 10));
    }

    static void tampilkanMenu() {
        System.out.println("=========================================");
        System.out.println("   SISTEM PENGELOLAAN BENGKEL: " + bengkel.getNamaBengkel());
        System.out.println("=========================================");
        System.out.println("1. Tambah Transaksi Servis Baru");
        System.out.println("2. Lihat Riwayat Transaksi");
        System.out.println("3. Cari Transaksi (No. Polisi)");
        System.out.println("4. Lihat Total Pemasukan Bengkel");
        System.out.println("5. Lihat Daftar Sparepart");
        System.out.println("0. Keluar");
        System.out.println("=========================================");
    }

    // Method untuk menambah transaksi baru
    static void tambahTransaksiBaru() {
        System.out.println("\n--- Tambah Transaksi Servis Baru ---");
        System.out.print("Masukkan No. Polisi: ");
        String noPolisi = scanner.nextLine();
        System.out.print("Masukkan Nama Pemilik: ");
        String namaPemilik = scanner.nextLine();
        System.out.print("Masukkan Merk Kendaraan: ");
        String merk = scanner.nextLine();
        System.out.print("Masukkan Tipe Kendaraan: ");
        String tipe = scanner.nextLine();

        System.out.println("Jenis Kendaraan: 1. Motor   2. Mobil");
        int jenisKendaraan = bacaIntInput("Pilih jenis kendaraan: ");

        Kendaraan kendaraan;
        if (jenisKendaraan == 2) {
            int jumlahSilinder = bacaIntInput("Masukkan jumlah silinder mobil: ");
            kendaraan = new Mobil(noPolisi, namaPemilik, merk, tipe, jumlahSilinder);
        } else {
            int kapasitasMesin = bacaIntInput("Masukkan kapasitas mesin motor (cc): ");
            kendaraan = new Motor(noPolisi, namaPemilik, merk, tipe, kapasitasMesin);
        }

        System.out.print("Masukkan tanggal servis (dd-mm-yyyy): ");
        String tanggal = scanner.nextLine();

        Transaksi transaksi = new Transaksi(kendaraan, tanggal);

        // Pilih jenis servis (bisa lebih dari satu)
        boolean tambahServisLagi = true;
        while (tambahServisLagi) {
            bengkel.tampilkanDaftarServis();
            int pilihServis = bacaIntInput("Pilih nomor jenis servis (0 jika selesai): ");
            ArrayList<JenisServis> listServis = bengkel.getDaftarJenisServis();
            if (pilihServis == 0) {
                tambahServisLagi = false;
            } else if (pilihServis >= 1 && pilihServis <= listServis.size()) {
                transaksi.tambahServis(listServis.get(pilihServis - 1));
                System.out.println("Servis ditambahkan.");
            } else {
                System.out.println("Pilihan tidak valid.");
            }
        }

        // Pilih sparepart (bisa lebih dari satu), dengan error handling stok
        boolean tambahPartLagi = true;
        while (tambahPartLagi) {
            bengkel.tampilkanDaftarSparePart();
            int pilihPart = bacaIntInput("Pilih nomor sparepart (0 jika selesai): ");
            ArrayList<SparePart> listPart = bengkel.getDaftarSparePart();
            if (pilihPart == 0) {
                tambahPartLagi = false;
            } else if (pilihPart >= 1 && pilihPart <= listPart.size()) {
                int jumlah = bacaIntInput("Masukkan jumlah: ");
                try {
                    transaksi.tambahSparePart(listPart.get(pilihPart - 1), jumlah);
                    System.out.println("Sparepart ditambahkan.");
                } catch (StokTidakCukupException e) {
                    System.out.println("Gagal: " + e.getMessage());
                } catch (IllegalArgumentException e) {
                    System.out.println("Gagal: " + e.getMessage());
                }
            } else {
                System.out.println("Pilihan tidak valid.");
            }
        }

        bengkel.tambahTransaksi(transaksi);
        System.out.println("\nTransaksi berhasil disimpan!");
        System.out.println(transaksi.cetakStruk());
    }

    // Method untuk mencari transaksi berdasarkan no polisi
    static void cariTransaksi() {
        System.out.print("Masukkan No. Polisi yang dicari: ");
        String noPolisi = scanner.nextLine();
        Transaksi hasil = bengkel.cariTransaksiByNoPolisi(noPolisi);
        if (hasil == null) {
            System.out.println("Transaksi dengan No. Polisi tersebut tidak ditemukan.");
        } else {
            System.out.println(hasil.cetakStruk());
        }
    }

    // Method bantu untuk membaca input integer dengan error handling
    static int bacaIntInput(String prompt) {
        int hasil = -1;
        boolean valid = false;
        while (!valid) {
            try {
                System.out.print(prompt);
                hasil = Integer.parseInt(scanner.nextLine().trim());
                valid = true;
            } catch (NumberFormatException e) {
                System.out.println("Input tidak valid! Masukkan angka.");
            }
        }
        return hasil;
    }
}
