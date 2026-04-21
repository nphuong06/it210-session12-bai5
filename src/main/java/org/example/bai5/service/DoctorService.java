package org.example.bai5.service;

import org.example.bai5.model.Doctor;
import org.example.bai5.repository.DoctorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DoctorService {
    private DoctorRepository doctorRepository;

    public DoctorService(DoctorRepository doctorRepository) {
        this.doctorRepository = doctorRepository;
    }

    public List<Doctor> findAll() {
        return doctorRepository.findAll();
    }

    public void addDoctor(Doctor doctor) {
        doctor.setId(System.currentTimeMillis());
        doctorRepository.findAll().add(doctor);
    }

    public void editDoctor(Long id, Doctor data) {
        Doctor doctor = findById(id);
        doctor.setName(data.getName());
        doctor.setSpeciality(data.getSpeciality());
        doctor.setPhone(data.getPhone());
    }

    public Doctor findById(Long id) {
        return doctorRepository.findAll()
                .stream().filter(d -> d.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
}
