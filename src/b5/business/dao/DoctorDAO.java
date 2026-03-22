package b5.business.dao;

import b5.business.model.Doctor;
import java.sql.*;
import java.util.*;

public class DoctorDAO {
    private Connection conn;

    public DoctorDAO(Connection conn) {
        this.conn = conn;
    }

    public List<Doctor> getAllDoctors() {
        List<Doctor> list = new ArrayList<>();
        String sql = "SELECT * FROM doctors";

        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new Doctor(
                        rs.getString("id"),
                        rs.getString("name"),
                        rs.getString("specialty")
                ));
            }
        } catch (Exception e) {
            System.out.println("Lỗi lấy danh sách!");
        }
        return list;
    }

    public boolean addDoctor(Doctor d) {
        String sql = "INSERT INTO doctors VALUES (?, ?, ?)";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, d.getId());
            ps.setString(2, d.getName());
            ps.setString(3, d.getSpecialty());
            return ps.executeUpdate() > 0;
        } catch (SQLIntegrityConstraintViolationException e) {
            System.out.println(" Trùng mã bác sĩ!");
        } catch (Exception e) {
            System.out.println("Lỗi thêm dữ liệu!");
        }
        return false;
    }

    public void countBySpecialty() {
        String sql = "SELECT specialty, COUNT(*) as total FROM doctors GROUP BY specialty";

        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                System.out.println(rs.getString("specialty") + " : " + rs.getInt("total"));
            }
        } catch (Exception e) {
            System.out.println("Lỗi thống kê!");
        }
    }
}