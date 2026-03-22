package b4;
import java.sql.*;

public class B4 {

    // Hàm lọc ký tự nguy hiểm
    public static String sanitizeInput(String input) {
        if (input == null) return "";

        input = input.replace("'", "");
        input = input.replace("--", "");
        input = input.replace(";", "");
        input = input.replace("\"", "");

        return input;
    }

    public static void main(String[] args) {

        // Giả lập input từ người dùng
        String userInput = "' OR '1'='1' --";

        try {
            // Kết nối DB
            Connection conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/hospital", "root", "Trandung2605");

            Statement stmt = conn.createStatement();

            // Lọc input
            String safeInput = sanitizeInput(userInput);

            // Tạo câu SQL an toàn hơn
            String sql = "SELECT * FROM patients WHERE name = '" + safeInput + "'";

            System.out.println("SQL sau khi xử lý: " + sql);

            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                System.out.println(
                        "ID: " + rs.getInt("id") +
                                ", Name: " + rs.getString("name")
                );
            }

            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}