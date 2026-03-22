package service;

import b5.business.dao.DoctorDAO;
import b5.business.model.Doctor;
import java.util.List;

public class DoctorService {
    private DoctorDAO dao;

    public DoctorService(DoctorDAO dao) {
        this.dao = dao;
    }

    public void showDoctors() {
        List<Doctor> list = dao.getAllDoctors();
        for (Doctor d : list) {
            System.out.println(d.getId() + " | " + d.getName() + " | " + d.getSpecialty());
        }
    }

    public void addDoctor(Doctor d) {
        if (d.getId().isEmpty() || d.getName().isEmpty()) {
            System.out.println(" Không được để trống!");
            return;
        }
        dao.addDoctor(d);
    }

    public void statistic() {
        dao.countBySpecialty();
    }
}