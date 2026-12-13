package com.example.doctorservice.repository;

import com.example.doctorservice.model.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

@Repository
public interface DoctorRepository extends JpaRepository<Doctor,Long> {

}
