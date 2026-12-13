package com.example.doctorservice.model.dto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DoctorRequest {
    private String name;
    private String specialization;
    private Integer experienceYears;
    private String email;
    private Boolean status;
}
