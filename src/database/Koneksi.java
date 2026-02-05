package database;
import java.sql.*;

public class Koneksi {
    public static Connection getKoneksi() {
        try {
            String url = "jdbc:mysql://localhost:3306/db_pakar_laptop";
            String user = "root";
            String pass = ""; // Sesuaikan password XAMPP Anda
            return DriverManager.getConnection(url, user, pass);
        } catch (SQLException e) {
            System.out.println("Koneksi Gagal: " + e.getMessage());
            return null;
        }
    }
}