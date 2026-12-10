# Sistem Toko Buku (Java OOP, MVC & JavaFX)

Proyek ini merupakan implementasi **Pemrograman Berbasis Objek (Object-Oriented Programming / OOP)** dalam bahasa Java berbasis **arsitektur MVC (Model–View–Controller)** dan antarmuka grafis **JavaFX** untuk mengelola katalog buku dan komik, pencatatan pesanan, serta penyimpanan data berbasis berkas (*File I/O* dan *Object Serialization*).

---

## 👤 Informasi Mahasiswa

* **Nama:** Shafira Muthia Az-Zahra  
* **NPM:** 2507071009  
* **Email:** [2507071009@students.unila.ac.id](mailto:2507071009@students.unila.ac.id)  
* **Program Studi:** Manajemen Informatika  
* **Universitas:** Universitas Lampung  

---

## 🚀 Fitur & Konsep PBO yang Diterapkan

1. **Encapsulation (Enkapsulasi)**  
   * Penggunaan akses `private` dan `protected` pada atribut entitas.
   * Validasi nilai input pada metode *setter* untuk mencegah data tidak valid (seperti ID/judul kosong maupun harga dan stok bernilai negatif).

2. **Abstraction & Inheritance (Abstraksi & Pewarisan)**  
   * Antarmuka (*interface*) `ItemToko` mendefinisikan kontrak perilaku umum setiap item katalog (`hitungSubtotal()`, `formatRingkasan()`, serta *getter* dasar).
   * `Buku` mengimplementasikan `ItemToko` dan `Serializable` sebagai *superclass*, sedangkan `Komik` mewarisi `Buku` (*subclass*) dengan tambahan atribut `volume`, `author`, dan `publisher`.

3. **Polymorphism (Polimorfisme & Method Overriding)**  
   * Metode `hitungSubtotal()`, `formatRingkasan()`, dan `tampilkanInfo()` di-*override* pada kelas `Komik` (termasuk perhitungan potongan paket 5% untuk volume kelipatan 5) serta dipanggil secara dinamis melalui referensi tipe `ItemToko`.

4. **Relasi Antar-Objek (Asosiasi & Agregasi)**  
   * Kelas `PesananToko` berelasi dengan objek `Pelanggan` dan menampung kumpulan objek polimorfik `ItemToko` untuk menghitung total transaksi pesanan.

5. **Exception Handling (`try-catch-finally`)**  
   * Penggunaan *custom exception* `DataBukuException` untuk validasi aturan bisnis, dipadukan dengan penanganan `NumberFormatException`, `IOException`, `ClassNotFoundException`, serta blok `finally` pada proses input dan operasi berkas.

6. **Collection Framework (`ArrayList` & `HashMap`)**  
   * `ArrayList<Buku>` digunakan untuk menjaga urutan daftar katalog item.
   * `HashMap<String, Buku>` digunakan untuk pencarian data buku/komik secara cepat berdasarkan kode ID.

7. **File I/O, Character Stream & Object Serialization**  
   * **Character Stream (`BufferedWriter` & `BufferedReader`):** Mengekspor dan membaca kembali laporan katalog dalam format teks (`laporan_toko_buku.txt`).
   * **Object Serialization & Deserialization (`ObjectOutputStream` & `ObjectInputStream`):** Menyimpan dan memulihkan objek `ArrayList<Buku>` secara utuh ke/dari berkas biner (`data_toko_buku.ser`).

8. **GUI Interaktif JavaFX & Arsitektur MVC**  
   * Pemisahan kode ke dalam package `model`, `view`, dan `controller`.
   * Pemanfaatan `Stage`, `Scene`, layout (`BorderPane`, `GridPane`, `VBox`, `HBox`), kontrol input (`TextField`, `ComboBox`, `Button`, `TextArea`, `Label`), dialog `Alert`, serta *event handling* dan validasi form.

---

## 📁 Struktur Package & Kelas (MVC)

| Package | Nama File | Tipe | Deskripsi |
| :--- | :--- | :--- | :--- |
| `com.mycompany.sistemtokobuku` | `SistemTokoBukuApp.java` | *Java Class (Main)* | *Entry point* aplikasi JavaFX (`extends Application`) yang merangkai Model, View, dan Controller. |
| `com.mycompany.sistemtokobuku` | `SistemTokoBuku.java` | *Java Class* | Kelas demo konsol awal untuk pengujian dasar enkapsulasi dan pewarisan. |
| `...sistemtokobuku.model` | `ItemToko.java` | *Java Interface* | Kontrak abstraksi perilaku item katalog toko buku. |
| `...sistemtokobuku.model` | `Buku.java` | *Java Class* | *Superclass* entitas buku yang mengimplementasikan `ItemToko` dan `Serializable`. |
| `...sistemtokobuku.model` | `Komik.java` | *Java Class* | *Subclass* turunan `Buku` dengan atribut `volume`, `author`, `publisher`, serta perilaku polimorfik. |
| `...sistemtokobuku.model` | `Pelanggan.java` | *Java Class* | Menyimpan data pelanggan (`kodePelanggan`, `nama`, `kota`). |
| `...sistemtokobuku.model` | `PesananToko.java` | *Java Class* | Mengelola relasi antara `Pelanggan` dan daftar `ItemToko` dalam satu pesanan. |
| `...sistemtokobuku.model` | `DataBukuException.java` | *Java Class* | *Custom exception* untuk menangani kesalahan validasi data domain toko buku. |
| `...sistemtokobuku.model` | `RepositoryToko.java` | *Java Class* | Mengelola penyimpanan `ArrayList`, indeks `HashMap`, File I/O `.txt`, dan serialisasi `.ser`. |
| `...sistemtokobuku.view` | `TokoBukuView.java` | *Java Class* | Membangun antarmuka pengguna JavaFX (`Stage`, `Scene`, form input, tombol aksi, dan area output). |
| `...sistemtokobuku.controller` | `TokoBukuController.java` | *Java Class* | Menghubungkan View dan Model, menangani *event* tombol, validasi form, dan blok `try-catch-finally`. |

---

## 💻 Cara Menjalankan Program

### Prasyarat
* **Java Development Kit (JDK)** versi 21 atau lebih baru (konfigurasi Maven proyek menggunakan release 26).
* **Apache Maven** (atau **Apache NetBeans IDE** dengan dukungan proyek Maven).
* Dependensi **OpenJFX (`org.openjfx:javafx-controls`)** yang otomatis diunduh melalui `pom.xml`.

### Langkah-langkah Menjalankan via Apache NetBeans
1. Buka proyek `SistemTokoBuku` di **Apache NetBeans**.
2. Klik kanan pada proyek -> pilih **Clean and Build** untuk mengunduh dependensi JavaFX dari `pom.xml`.
3. Klik kanan pada proyek -> pilih **Run Maven** -> **Other Goals...**, ketik `javafx:run`, lalu klik **OK**.

### Langkah-langkah Menjalankan via Terminal / Command Prompt

1. **Clone repository ini:**
   ```bash
   git clone [https://github.com/username-anda/repository-anda.git](https://github.com/username-anda/repository-anda.git)
   cd repository-anda
