import java.sql.*;
import java.util.ArrayList;

public class DatabaseHelper {
    static final String DB_URL = "jdbc:mysql://localhost/klinik_db";
    static final String USER = "root";
    static final String PASS = ""; 

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL, USER, PASS);
    }

    // --- FITUR CREATE ---
    public static void createPasien(Pasien p) {
        String sql = "INSERT INTO pasien (id, nama, tgl_lahir, keluhan) VALUES (?, ?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, p.getId());
            stmt.setString(2, p.getNama());
            stmt.setDate(3, new java.sql.Date(p.getTanggalLahir().getTime()));
            stmt.setString(4, p.getKeluhan());
            stmt.executeUpdate();
            System.out.println("[SUKSES] Data berhasil disimpan ke Database.");
        } catch (SQLException e) {
            System.out.println("[ERROR DB] Gagal simpan: " + e.getMessage());
        }
    }

    // --- FITUR READ ---
    public static ArrayList<Pasien> readAllPasien() {
        ArrayList<Pasien> listPasien = new ArrayList<>();
        String sql = "SELECT * FROM pasien";
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Pasien p = new Pasien(
                    rs.getString("nama"),
                    rs.getString("id"),
                    rs.getDate("tgl_lahir"),
                    rs.getString("keluhan")
                );
                listPasien.add(p);
            }
        } catch (SQLException e) {
            System.out.println("[ERROR DB] Gagal baca data: " + e.getMessage());
        }
        return listPasien;
    }

    // --- FITUR UPDATE ---
    public static void updatePasien(String id, String keluhanBaru) {
        String sql = "UPDATE pasien SET keluhan = ? WHERE id = ?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, keluhanBaru);
            stmt.setString(2, id);
            int rows = stmt.executeUpdate();
            if (rows > 0) System.out.println("[SUKSES] Data berhasil diperbarui.");
            else System.out.println("[INFO] ID Pasien tidak ditemukan.");
        } catch (SQLException e) {
            System.out.println("[ERROR DB] Gagal update: " + e.getMessage());
        }
    }

    // --- FITUR DELETE ---
    public static void deletePasien(String id) {
        String sql = "DELETE FROM pasien WHERE id = ?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, id);
            int rows = stmt.executeUpdate();
            if (rows > 0) System.out.println("[SUKSES] Data berhasil dihapus.");
            else System.out.println("[INFO] ID Pasien tidak ditemukan.");
        } catch (SQLException e) {
            System.out.println("[ERROR DB] Gagal hapus: " + e.getMessage());
        }
    }
}