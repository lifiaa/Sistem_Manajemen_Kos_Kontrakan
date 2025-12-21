# Sistem Manajemen Kos/Kontrakan

Aplikasi "Sistem Manajemen Kos" adalah perangkat lunak berbasis Desktop (Java Swing) yang dirancang untuk membantu pemilik kos dalam mengelola data kamar, memantau status hunian, dan mengelola tarif harga secara efisien.

## 📋 Fitur Utama
1.  **Sistem Login Keamanan**: Memastikan hanya admin yang dapat mengakses data. Fitur ini dilengkapi dengan *Exception Handling* untuk menangani kesalahan input.
2.  **Dashboard Utama**: Panel navigasi pusat untuk mengakses seluruh fitur aplikasi.
3.  **Manajemen Data Kamar (CRUD)**:
    * **Tambah Kamar**: Menambahkan ID, Nomor, Harga, dan Status Kamar.
    * **Hapus Kamar**: Menghapus data kamar yang sudah tidak tersedia.
4.  **Laporan & Monitoring**: Menampilkan daftar seluruh kamar dalam bentuk tabel (JTable) untuk memudahkan pemantauan.
5.  **Pencarian & Pengurutan**: Mencari nomor kamar spesifik dan mengurutkan daftar berdasarkan harga.

## 🛠️ Teknologi yang Digunakan
* **Bahasa Pemrograman**: Java SE
* **GUI Framework**: Java Swing & AWT
* **Build Tool**: Maven
* **Version Control**: Git (dengan implementasi Branching & Merging)
* **Penyimpanan Data**: File CSV (melalui kelas `FileUtil`)

## 🚀 Cara Menjalankan Aplikasi
1.  **Prasyarat**: Pastikan kamu sudah menginstal JDK 11 atau versi yang lebih baru.
2.  **Clone Repositori**:
    ```bash
    git clone [https://github.com/lifiaa/Sistem_Manajemen_Kos_Kontrakan.git](https://github.com/lifiaa/Sistem_Manajemen_Kos_Kontrakan.git)
    ```
3.  **Buka Proyek**: Buka folder proyek menggunakan IDE favorit kamu (IntelliJ IDEA, NetBeans, atau Eclipse).
4.  **Run Application**: Cari file `Main.java` di dalam package `org.example.app`, klik kanan, lalu pilih **Run**.

## 🔑 Akun Akses (Login)
Untuk keperluan pengujian, gunakan kredensial berikut:
* **Username**: `admin`
* **Password**: `admin123`

## 📂 Struktur Proyek
* `src/main/java/org/example/app/Main.java`: Entry point aplikasi.
* `org.example.app.view`: Berisi semua frame GUI (Login, Dashboard, FormKamar, LaporanKamar).
* `org.example.app.util`: Berisi utilitas untuk manajemen file (CSV).
* `data/kamar.csv`: Tempat penyimpanan data kamar secara lokal.

---
*Proyek ini dikembangkan sebagai bagian dari tugas praktikum Pemrograman Lanjut.*