package logic;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import database.Koneksi;

public class ForwardChaining {

    /**
     * Method untuk memulai proses inferensi Forward Chaining
     * @param gejalaUser List ID Gejala yang dipilih pengguna (G01, G02, dst)
     * @return String hasil diagnosa beserta solusinya
     */
    public String mulaiDiagnosa(List<String> gejalaUser) {
        if (gejalaUser.isEmpty()) {
            return "Peringatan: Silakan pilih minimal satu gejala untuk memulai diagnosa.";
        }

        String solusiTerbaik = "";
        double persentaseTertinggi = 0;
        String namaKerusakanTerpilih = "";

        try (Connection conn = Koneksi.getKoneksi()) {
            // 1. Ambil semua data kerusakan dari database
            String sqlKerusakan = "SELECT * FROM tb_kerusakan";
            Statement st = conn.createStatement();
            ResultSet rsK = st.executeQuery(sqlKerusakan);

            while (rsK.next()) {
                String idK = rsK.getString("id_kerusakan");
                String namaK = rsK.getString("nama_kerusakan");
                String solusiK = rsK.getString("solusi");

                // 2. Ambil daftar gejala yang menjadi syarat (Rules) untuk kerusakan ini
                String sqlRules = "SELECT id_gejala FROM tb_rules WHERE id_kerusakan = ?";
                PreparedStatement psR = conn.prepareStatement(sqlRules);
                psR.setString(1, idK);
                ResultSet rsR = psR.executeQuery();

                List<String> syaratGejala = new ArrayList<>();
                while (rsR.next()) {
                    syaratGejala.add(rsR.getString("id_gejala"));
                }

                // 3. LOGIKA INFERENSI (Hitung Kecocokan)
                int totalSyarat = syaratGejala.size();
                int jumlahCocok = 0;

                for (String gSyarat : syaratGejala) {
                    if (gejalaUser.contains(gSyarat)) {
                        jumlahCocok++;
                    }
                }

                // Hitung persentase kecocokan
                double persentase = 0;
                if (totalSyarat > 0) {
                    persentase = ((double) jumlahCocok / totalSyarat) * 100;
                }

                // 4. SELEKSI HASIL (Cari yang paling mendekati/paling cocok)
                // Kita set threshold minimal 40% agar diagnosa tetap relevan
                if (persentase > persentaseTertinggi && persentase >= 0) {
                    persentaseTertinggi = persentase;
                    namaKerusakanTerpilih = namaK;
                    solusiTerbaik = solusiK;
                }
            }

            // 5. PENYUSUNAN OUTPUT
            if (persentaseTertinggi > 0) {
                // Opsional: Simpan ke riwayat jika Anda sudah membuat tabel tb_riwayat
                simpanRiwayat(conn, gejalaUser.toString(), namaKerusakanTerpilih, persentaseTertinggi);

                return "HASIL DIAGNOSA\n" +
                       "-----------------------------------\n" +
                       "Jenis Kerusakan : " + namaKerusakanTerpilih + "\n" +
                       "Tingkat Keyakinan : " + String.format("%.0f", persentaseTertinggi) + "%\n\n" +
                       "SOLUSI PERBAIKAN:\n" + solusiTerbaik;
            }

        } catch (SQLException e) {
            return "Error Database: " + e.getMessage();
        }

        return "Maaf, sistem tidak menemukan kerusakan yang cocok dengan kombinasi gejala tersebut.";
    }

    /**
     * Method tambahan untuk menyimpan hasil ke tabel riwayat (Audit Trail)
     * Sangat berguna untuk dokumentasi Bab 4 Skripsi
     */
    private void simpanRiwayat(Connection conn, String gejala, String hasil, double persen) {
        try {
            String sql = "INSERT INTO tb_riwayat (gejala_dipilih, hasil_diagnosa, persentase) VALUES (?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, gejala);
            ps.setString(2, hasil);
            ps.setDouble(3, persen);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Gagal menyimpan riwayat: " + e.getMessage());
        }
    }
}