CREATE DATABASE IF NOT EXISTS db_pakar_laptop;
USE db_pakar_laptop;

CREATE TABLE tb_kerusakan (
    id_kerusakan CHAR(3) PRIMARY KEY,
    nama_kerusakan VARCHAR(100),
    solusi TEXT
);

CREATE TABLE tb_gejala (
    id_gejala CHAR(3) PRIMARY KEY,
    nama_gejala VARCHAR(200)
);

CREATE TABLE tb_rules (
    id_rule INT AUTO_INCREMENT PRIMARY KEY,
    id_kerusakan CHAR(3),
    id_gejala CHAR(3),
    FOREIGN KEY (id_kerusakan) REFERENCES tb_kerusakan(id_kerusakan),
    FOREIGN KEY (id_gejala) REFERENCES tb_gejala(id_gejala)
);

-- Data Sampel untuk Skripsi
-- Input Gejala
INSERT INTO tb_gejala (id_gejala, nama_gejala) VALUES 
('G01', 'Laptop mati total (tidak ada lampu indikator)'),
('G02', 'Lampu indikator charger tidak menyala saat dicolok'),
('G03', 'Laptop sering mati mendadak saat aplikasi berat'),
('G04', 'Kipas berputar sangat kencang dan berisik'),
('G05', 'Suhu casing terasa sangat panas'),
('G06', 'Muncul layar biru (Blue Screen) secara acak'),
('G07', 'Terdengar bunyi klik berulang dari dalam'),
('G08', 'Proses booting sangat lambat/stuck di logo'),
('G09', 'Layar menampilkan garis-garis'),
('G10', 'Gambar di layar bergetar atau berkedip');

-- Input Kerusakan
INSERT INTO tb_kerusakan (id_kerusakan, nama_kerusakan, solusi) VALUES 
('P01', 'Kerusakan Jalur Power/Adaptor', 'Cek kabel power atau ganti adaptor.'),
('P02', 'Masalah Overheat', 'Bersihkan fan dan ganti thermal paste.'),
('P03', 'Kerusakan Harddisk/SSD', 'Backup data dan ganti drive baru.'),
('P04', 'Masalah RAM/OS', 'Bersihkan pin RAM atau instal ulang OS.'),
('P05', 'Kerusakan Panel LCD', 'Ganti panel LCD atau kabel flexible.');

-- Input Rules
INSERT INTO tb_rules (id_kerusakan, id_gejala) VALUES 
('P01', 'G01'), ('P01', 'G02'),
('P02', 'G03'), ('P02', 'G04'), ('P02', 'G05'),
('P03', 'G07'), ('P03', 'G08'),
('P04', 'G06'),
('P05', 'G09'), ('P05', 'G10');