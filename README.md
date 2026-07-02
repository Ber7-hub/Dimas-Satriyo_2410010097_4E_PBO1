# Sistem Pengelolaan Bengkel Motor

Proyek ini adalah aplikasi sederhana pengelolaan transaksi servis kendaraan menggunakan Java sebagai tugas akhir (UAS) dari mata kuliah Pemrograman Berbasis Objek 1 (PBO).

## Deskripsi

Aplikasi ini digunakan untuk mencatat data kendaraan (motor/mobil) yang masuk servis, memilih jenis servis dan sparepart yang digunakan, lalu menghitung total biaya dan mencetak struk transaksi. Aplikasi juga menyimpan riwayat seluruh transaksi, dapat mencari transaksi berdasarkan nomor polisi, menampilkan total pemasukan bengkel, serta menampilkan daftar sparepart beserta stoknya.

Aplikasi ini mengimplementasikan beberapa konsep penting dalam pemrograman berorientasi objek (OOP) seperti Class, Object, Atribut, Method Constructor, Method Mutator, Method Accessor, Encapsulation, Inheritance, Polymorphism, Seleksi, Perulangan, IO Sederhana, Array, dan Error Handling.

## Cara Menjalankan

```bash
cd src/sistem/pengelolaan/bengkel/motor
javac *.java
java Main
```

## Penjelasan Kode

Berikut adalah bagian kode yang relevan dengan konsep OOP yang dijelaskan:

1. **Class** adalah template atau blueprint dari object. Pada kode ini, `Kendaraan`, `Motor`, `Mobil`, `JenisServis`, `SparePart`, `Transaksi`, `Bengkel`, dan `Main` adalah contoh dari class.

```java
public abstract class Kendaraan {
    ...
}

public class Motor extends Kendaraan {
    ...
}

public class Bengkel {
    ...
}
```

2. **Object** adalah instance dari class. Pada kode ini, `new Motor(...)`, `new Transaksi(...)`, dan `new Bengkel(...)` adalah contoh pembuatan object.

```java
Bengkel bengkel = new Bengkel("Bengkel Maju Jaya");
kendaraan = new Motor(noPolisi, namaPemilik, merk, tipe, kapasitasMesin);
Transaksi transaksi = new Transaksi(kendaraan, tanggal);
```

3. **Atribut** adalah variabel yang ada dalam class. Pada kode ini, `noPolisi`, `namaPemilik`, `stok`, dan `biayaJasa` adalah contoh atribut.

```java
private String noPolisi;
private String namaPemilik;
private double biayaJasa;
private int stok;
```

4. **Constructor** adalah method yang pertama kali dijalankan pada saat pembuatan object. Pada kode ini, constructor ada di setiap class, termasuk yang memanggil `super()` pada class turunan.

```java
public Kendaraan(String noPolisi, String namaPemilik, String merk, String tipe) {
    this.noPolisi = noPolisi;
    this.namaPemilik = namaPemilik;
    this.merk = merk;
    this.tipe = tipe;
}

public Motor(String noPolisi, String namaPemilik, String merk, String tipe, int kapasitasMesin) {
    super(noPolisi, namaPemilik, merk, tipe);
    this.kapasitasMesin = kapasitasMesin;
}
```

5. **Mutator** atau setter digunakan untuk mengubah nilai dari suatu atribut. Pada kode ini, `setStok`, `setHarga`, dan `setNamaPemilik` adalah contoh method mutator.

```java
public void setStok(int stok) {
    this.stok = stok;
}

public void setHarga(double harga) {
    this.harga = harga;
}
```

6. **Accessor** atau getter digunakan untuk mengambil nilai dari suatu atribut. Pada kode ini, `getNoPolisi`, `getKapasitasMesin`, dan `getStok` adalah contoh method accessor.

```java
public String getNoPolisi() {
    return noPolisi;
}

public int getStok() {
    return stok;
}
```

7. **Encapsulation** adalah konsep menyembunyikan data dengan membuat atribut menjadi private dan hanya bisa diakses melalui method. Pada kode ini, seluruh atribut di semua class dienkapsulasi dan hanya bisa diakses melalui method getter dan setter.

```java
private String namaPart;
private double harga;
private int stok;
```

8. **Inheritance** adalah konsep di mana sebuah class bisa mewarisi property dan method dari class lain. Pada kode ini, `Motor` dan `Mobil` mewarisi `Kendaraan` dengan sintaks `extends`.

```java
public class Motor extends Kendaraan {
    ...
}

public class Mobil extends Kendaraan {
    ...
}
```

9. **Polymorphism** adalah konsep di mana sebuah nama dapat digunakan untuk merujuk ke beberapa tipe atau bentuk objek berbeda, sehingga method dengan nama sama bisa berperilaku berbeda tergantung tipe objeknya. Pada kode ini, method `hitungBiayaJasaTambahan()` dan `getJenisKendaraan()` bersifat `abstract` di `Kendaraan`, kemudian di-override secara berbeda oleh `Motor` dan `Mobil`.

```java
// Di class Kendaraan (abstract)
public abstract double hitungBiayaJasaTambahan();
public abstract String getJenisKendaraan();

// Override di Motor
@Override
public double hitungBiayaJasaTambahan() {
    if (kapasitasMesin > 150) {
        return BIAYA_JASA_DASAR_MOTOR + 10000;
    }
    return BIAYA_JASA_DASAR_MOTOR;
}

// Override di Mobil
@Override
public double hitungBiayaJasaTambahan() {
    if (jumlahSilinder > 4) {
        return BIAYA_JASA_DASAR_MOBIL + 30000;
    }
    return BIAYA_JASA_DASAR_MOBIL;
}
```

10. **Seleksi** adalah statement kontrol yang digunakan untuk membuat keputusan berdasarkan kondisi. Pada kode ini, digunakan seleksi `switch-case` untuk menu utama di `Main` dan `if-else` untuk validasi stok maupun perhitungan biaya jasa tambahan.

```java
switch (pilihan) {
    case 1:
        tambahTransaksiBaru();
        break;
    case 2:
        bengkel.tampilkanRiwayat();
        break;
    default:
        System.out.println("Pilihan tidak valid. Coba lagi.");
}
```

11. **Perulangan** adalah statement kontrol yang digunakan untuk menjalankan blok kode berulang kali. Pada kode ini, digunakan `while` untuk menu utama dan input berulang, serta `for` untuk menampilkan daftar servis, sparepart, dan riwayat transaksi.

```java
for (int i = 0; i < daftarSparePart.size(); i++) {
    System.out.println((i + 1) + ". " + daftarSparePart.get(i));
}
```

12. **Input Output Sederhana** digunakan untuk menerima input dari user dan menampilkan output ke user. Pada kode ini, digunakan class `Scanner` untuk menerima input dan `System.out.println`/`printf` untuk menampilkan output, termasuk mencetak struk transaksi.

```java
Scanner scanner = new Scanner(System.in);
System.out.print("Masukkan No. Polisi: ");
String noPolisi = scanner.nextLine();

System.out.printf("Total pemasukan bengkel: Rp%,.0f%n", bengkel.totalPemasukan());
```

13. **Array** adalah struktur data yang digunakan untuk menyimpan beberapa nilai dalam satu variabel. Pada kode ini, digunakan `ArrayList` untuk menyimpan `daftarJenisServis`, `daftarSparePart`, dan `riwayatTransaksi`.

```java
private ArrayList<JenisServis> daftarJenisServis;
private ArrayList<SparePart> daftarSparePart;
private ArrayList<Transaksi> riwayatTransaksi;
```

14. **Error Handling** digunakan untuk menangani error yang mungkin terjadi saat runtime. Pada kode ini, digunakan custom exception `StokTidakCukupException` serta `try-catch` untuk validasi stok dan input angka.

```java
public class StokTidakCukupException extends Exception {
    public StokTidakCukupException(String message) {
        super(message);
    }
}

try {
    transaksi.tambahSparePart(listPart.get(pilihPart - 1), jumlah);
} catch (StokTidakCukupException e) {
    System.out.println("Gagal: " + e.getMessage());
} catch (IllegalArgumentException e) {
    System.out.println("Gagal: " + e.getMessage());
}
```

## Struktur Class

- `Kendaraan` (abstract) — induk dari `Motor` dan `Mobil`
- `Motor`, `Mobil` — turunan dari `Kendaraan`, masing-masing punya perhitungan biaya jasa tambahan sendiri
- `JenisServis` — data jenis servis (Ganti Oli, Tune Up, dll)
- `SparePart` — data sparepart bengkel
- `Transaksi` — satu transaksi servis (gabungan kendaraan, servis, sparepart)
- `StokTidakCukupException` — exception khusus untuk error stok
- `Bengkel` — controller yang menyimpan semua data master & riwayat transaksi
- `Main` — menu interaktif menggunakan Scanner

## Fitur Program

1. Tambah transaksi servis baru (input data kendaraan, pilih servis & sparepart)
2. Lihat riwayat seluruh transaksi
3. Cari transaksi berdasarkan No. Polisi
4. Lihat total pemasukan bengkel
5. Lihat daftar sparepart & stoknya

## Usulan Nilai

| No  | Materi         |  Nilai  |
| :-: | -------------- | :-----: |
|  1  | Class          |    5    |
|  2  | Object         |    5    |
|  3  | Atribut        |    5    |
|  4  | Constructor    |    5    |
|  5  | Mutator        |    5    |
|  6  | Accessor       |    5    |
|  7  | Encapsulation  |    5    |
|  8  | Inheritance    |    5    |
|  9  | Polymorphism   |   10    |
| 10  | Seleksi        |    5    |
| 11  | Perulangan     |    5    |
| 12  | IO Sederhana   |   10    |
| 13  | Array          |   15    |
| 14  | Error Handling |   15    |
|     | **TOTAL**      | **100** |

## Pembuat

Nama: Dimas Satriyo
NPM: 2410010097