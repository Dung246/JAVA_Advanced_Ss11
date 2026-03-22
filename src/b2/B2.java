package b2;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.ResultSet;

public class B2 {

    public static void main(String[] args) {

        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;

        try {
            conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/Hospital_DB?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC",
                    "root",
                    "Trandung2605"
            );

            stmt = conn.createStatement();

            stmt.executeUpdate(
                    "CREATE TABLE IF NOT EXISTS Pharmacy (" +
                            "id INT AUTO_INCREMENT PRIMARY KEY, " +
                            "medicine_name VARCHAR(255), " +
                            "stock INT)"
            );

            stmt.executeUpdate(
                    "INSERT INTO Pharmacy (medicine_name, stock) VALUES " +
                            "('Paracetamol', 100), " +
                            "('Aspirin', 50), " +
                            "('Vitamin C', 200)"
            );

            rs = stmt.executeQuery("SELECT medicine_name, stock FROM Pharmacy");

            while (rs.next()) {
                String name = rs.getString("medicine_name");
                int stock = rs.getInt("stock");

                System.out.println("Thuốc: " + name + " | Tồn kho: " + stock);
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try { if (rs != null) rs.close(); } catch (Exception e) {}
            try { if (stmt != null) stmt.close(); } catch (Exception e) {}
            try { if (conn != null) conn.close(); } catch (Exception e) {}
        }
    }
}