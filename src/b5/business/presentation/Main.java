package b5.business.presentation;

import b5.business.dao.DoctorDAO;
import b5.business.model.Doctor;
import service.DoctorService;

import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        try {
            Connection conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/hospital", "root", "123456");

            DoctorDAO dao = new DoctorDAO(conn);
            DoctorService service = new DoctorService(dao);

            Scanner sc = new Scanner(System.in);

            while (true) {
                System.out.println("\n===== MENU =====");
                System.out.println("1. Xem danh sách bác sĩ");
                System.out.println("2. Thêm bác sĩ");
                System.out.println("3. Thống kê chuyên khoa");
                System.out.println("4. Thoát");
                System.out.print("Chọn: ");

                int choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1:
                        service.showDoctors();
                        break;

                    case 2:
                        System.out.print("Nhập ID: ");
                        String id = sc.nextLine();

                        System.out.print("Nhập tên: ");
                        String name = sc.nextLine();

                        System.out.print("Nhập chuyên khoa: ");
                        String sp = sc.nextLine();

                        service.addDoctor(new Doctor(id, name, sp));
                        break;

                    case 3:
                        service.statistic();
                        break;

                    case 4:
                        System.out.println("Thoát...");
                        return;

                    default:
                        System.out.println("Sai lựa chọn!");
                }
            }

        } catch (Exception e) {
            System.out.println("Lỗi kết nối DB!");
        }
    }
}