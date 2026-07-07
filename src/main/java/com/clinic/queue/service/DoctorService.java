package com.clinic.queue.service;

import com.clinic.queue.entity.Doctor;
import com.clinic.queue.entity.User;
import com.clinic.queue.exception.ResourceNotFoundException;
import com.clinic.queue.repository.DoctorRepository;
import com.clinic.queue.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DoctorService {

    private final DoctorRepository doctorRepository;
    private final UserRepository userRepository;

    public Doctor create(Doctor doctor) {

        Long userId = doctor.getUser().getId();

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found: " + userId));

        doctor.setUser(user);

        return doctorRepository.save(doctor);
    }

    public Doctor getById(Long doctorId) {
        return doctorRepository.findById(doctorId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Doctor not found: " + doctorId));
    }

    public Doctor getByUserId(Long userId) {
        return doctorRepository.findByUserId(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Doctor profile not found"));
    }

    public List<Doctor> listAll() {
        return doctorRepository.findAll();
    }

    public List<Doctor> listByDepartment(String department) {
        return doctorRepository.findByDepartmentIgnoreCase(department);
    }

    @Transactional
    public Doctor setAvailability(Long doctorId, boolean available) {

        Doctor doctor = getById(doctorId);
        doctor.setAvailable(available);

        return doctorRepository.save(doctor);
    }
}