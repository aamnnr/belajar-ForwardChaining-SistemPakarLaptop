package ui;
import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import database.Koneksi;
import logic.ForwardChaining;

public class FormUtama extends JFrame {
    private JPanel panelGejala;
    private JTextArea txtHasil;
    private List<JCheckBox> listCheckbox = new ArrayList<>();

    public FormUtama() {
        setTitle("Sistem Pakar Diagnosa Laptop - Forward Chaining");
        setSize(500, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Header
        JLabel lblTitle = new JLabel("Pilih Gejala yang Dirasakan:", JLabel.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 16));
        add(lblTitle, BorderLayout.NORTH);

        // Panel Gejala (Dinamis dari Database)
        panelGejala = new JPanel();
        panelGejala.setLayout(new BoxLayout(panelGejala, BoxLayout.Y_AXIS));
        loadGejala();
        JScrollPane scrollGejala = new JScrollPane(panelGejala);
        add(scrollGejala, BorderLayout.CENTER);

        // Panel Bawah (Tombol & Hasil)
        JPanel panelBawah = new JPanel(new BorderLayout());
        JButton btnDiagnosa = new JButton("Proses Diagnosa");
        txtHasil = new JTextArea(8, 30);
        txtHasil.setEditable(false);
        txtHasil.setLineWrap(true);
        txtHasil.setWrapStyleWord(true);
        
        panelBawah.add(btnDiagnosa, BorderLayout.NORTH);
        panelBawah.add(new JScrollPane(txtHasil), BorderLayout.CENTER);
        add(panelBawah, BorderLayout.SOUTH);

        // Event Klik
        btnDiagnosa.addActionListener(e -> {
            List<String> terpilih = new ArrayList<>();
            for (JCheckBox cb : listCheckbox) {
                if (cb.isSelected()) {
                    // Ambil ID Gejala dari nama (Format: "G01 - Nama Gejala")
                    terpilih.add(cb.getText().substring(0, 3));
                }
            }
            ForwardChaining fc = new ForwardChaining();
            txtHasil.setText(fc.mulaiDiagnosa(terpilih));
        });
    }

    private void loadGejala() {
        try (Connection conn = Koneksi.getKoneksi()) {
            String sql = "SELECT * FROM tb_gejala";
            ResultSet rs = conn.createStatement().executeQuery(sql);
            while (rs.next()) {
                JCheckBox cb = new JCheckBox(rs.getString("id_gejala") + " - " + rs.getString("nama_gejala"));
                listCheckbox.add(cb);
                panelGejala.add(cb);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal ambil data gejala: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FormUtama().setVisible(true));
    }
}