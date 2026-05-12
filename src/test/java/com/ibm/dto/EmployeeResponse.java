package com.ibm.dto;

import lombok.Data;

@Data
public class EmployeeResponse {

    private Long id;
    private String firstName;
    private String lastName;
    private String email;

    private DepartmentDTO department;
}