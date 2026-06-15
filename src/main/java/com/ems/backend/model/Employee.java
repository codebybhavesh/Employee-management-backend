package com.ems.backend.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "emp")
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message="Name cannot be empty")
    private String name;

    @NotBlank(message = "email cannot be empty")
    private String email;

    @NotBlank(message = "Phone cannot be empty")
    private String phone;
    private String department;
    private String position;
    private String salary;
    private LocalDate joiningDate;
    private String status;
}