# Sistem Pakar Diagnosa Laptop

Sistem Pakar Diagnosa Laptop adalah aplikasi berbasis Java yang menggunakan metode Forward Chaining untuk mendiagnosa kerusakan laptop berdasarkan gejala yang dipilih pengguna. Sistem ini dirancang untuk membantu pengguna dalam mengidentifikasi masalah laptop secara otomatis melalui antarmuka grafis sederhana.

## Fitur Utama

- **Diagnosa Otomatis**: Menggunakan algoritma Forward Chaining untuk mencocokkan gejala dengan aturan kerusakan.
- **Antarmuka Grafis**: Menggunakan Java Swing untuk kemudahan penggunaan.
- **Database MySQL**: Menyimpan data gejala, kerusakan, aturan, dan riwayat diagnosa.
- **Riwayat Diagnosa**: Menyimpan hasil diagnosa untuk dokumentasi dan audit trail.
- **Persentase Keyakinan**: Menghitung tingkat kecocokan antara gejala dan kerusakan.

## Persyaratan Sistem

- **Java Development Kit (JDK)**: Versi 8 atau lebih tinggi.
- **MySQL Server**: Untuk penyimpanan data.
- **MySQL Connector/J**: Driver JDBC untuk koneksi Java ke MySQL (sudah disertakan di folder `lib/`).

## Instalasi

1. **Clone atau Download Proyek**:
   - Unduh atau clone repositori ini ke komputer Anda.

2. **Setup Database**:
   - Pastikan MySQL Server sudah terinstall dan berjalan.
   - Buat database baru dengan nama `db_pakar_laptop`.
   - Import file SQL dari `db/db_pakar_laptop.sql` ke database tersebut.
     ```sql
     mysql -u root -p db_pakar_laptop < db/db_pakar_laptop.sql
     ```

3. **Konfigurasi Koneksi Database**:
   - Buka file `src/database/Koneksi.java`.
   - Sesuaikan parameter koneksi (host, port, username, password) sesuai dengan setup MySQL Anda.

4. **Compile dan Jalankan**:
   - Pastikan classpath menyertakan MySQL Connector/J.
   - Compile semua file Java:
     ```
     javac -cp "lib/mysql-connector-j-9.6.0.jar" src/**/*.java
     ```
   - Jalankan aplikasi:
     ```
     java -cp "lib/mysql-connector-j-9.6.0.jar:src" ui.FormUtama
     ```

## Cara Penggunaan

1. **Jalankan Aplikasi**:
   - Jalankan perintah di atas atau buka file `main.java` jika ada entry point utama.

2. **Pilih Gejala**:
   - Pada antarmuka utama, centang gejala-gejala yang dialami laptop Anda.
   - Gejala diambil secara dinamis dari database.

3. **Proses Diagnosa**:
   - Klik tombol "Proses Diagnosa".
   - Sistem akan menampilkan hasil diagnosa, termasuk jenis kerusakan, tingkat keyakinan, dan solusi perbaikan.

4. **Riwayat**:
   - Hasil diagnosa otomatis disimpan ke tabel `tb_riwayat` untuk referensi.

## Struktur Proyek

- `src/database/Koneksi.java`: Kelas untuk koneksi ke database MySQL.
- `src/logic/ForwardChaining.java`: Implementasi algoritma Forward Chaining.
- `src/ui/FormUtama.java`: Antarmuka grafis utama menggunakan Swing.
- `db/db_pakar_laptop.sql`: Skema dan data awal database.
- `lib/mysql-connector-j-9.6.0.jar`: Driver MySQL Connector/J.

## Teknologi yang Digunakan

- **Bahasa Pemrograman**: Java
- **Framework UI**: Java Swing
- **Database**: MySQL
- **Metode Inferensi**: Forward Chaining

## Kontribusi

Jika Anda ingin berkontribusi pada proyek ini:

1. Fork repositori ini.
2. Buat branch baru untuk fitur atau perbaikan.
3. Lakukan commit perubahan.
4. Push ke branch Anda.
5. Buat Pull Request.

## Lisensi

Proyek ini menggunakan lisensi MIT. Lihat file `LICENSE` untuk detail lebih lanjut.

## Kontak

Jika ada pertanyaan atau masalah, silakan hubungi pengembang atau buat issue di repositori ini.
