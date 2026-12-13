package com.example.doctorservice.controller;

import com.example.doctorservice.model.dto.DoctorRequest;
import com.example.doctorservice.model.dto.DoctorResponse;
import com.example.doctorservice.model.entity.Doctor;
import com.example.doctorservice.repository.DoctorRepository;
import com.example.doctorservice.service.DoctorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/doctors")
@RequiredArgsConstructor
public class DoctorController {
    private final DoctorService doctorService;
    @GetMapping
    public ResponseEntity<List<DoctorResponse>> getAllDoctors(){
        return ResponseEntity.ok(doctorService.getAllDoctors());
    }
    @PostMapping
    public ResponseEntity<Doctor> createDoctor(@RequestBody DoctorRequest doctorRequest){
        return ResponseEntity.status(HttpStatus.CREATED).body(doctorService.createDoctor(doctorRequest));
    }
}
