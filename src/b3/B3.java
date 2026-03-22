package b3;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.util.Scanner;

public class B3 {

    public static void main(String[] args) {

        Connection conn = null;
        Statement stmt = null;
        Scanner sc = new Scanner(System.in);

        try {
            conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/Hospital_DB?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC",
                    "root",
                    "Trandung2605"
            );

            stmt = conn.createStatement();

            // Tạo bảng nếu chưa có
            stmt.executeUpdate(
                    "CREATE TABLE IF NOT EXISTS Beds (" +
                            "bed_id VARCHAR(50) PRIMARY KEY, " +
                            "bed_status VARCHAR(50))"
            );

            // Thêm dữ liệu mẫu
            stmt.executeUpdate(
                    "INSERT IGNORE INTO Beds (bed_id, bed_status) VALUES " +
                            "('Bed_1', 'Trống')," +
                            "('Bed_2', 'Trống')," +
                            "('Bed_3', 'Trống')"
            );

            System.out.print("Nhập mã giường: ");
            String inputId = sc.nextLine();

            String sql = "UPDATE Beds SET bed_status = 'Đang sử dụng' WHERE bed_id = '" + inputId + "'";

            int rows = stmt.executeUpdate(sql);

            if (rows == 0) {
                System.out.println("Không tồn tại mã giường: " + inputId);
            } else {
                System.out.println(" Cập nhật giường thành công!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try { if (stmt != null) stmt.close(); } catch (Exception e) {}
            try { if (conn != null) conn.close(); } catch (Exception e) {}
        }
    }
}