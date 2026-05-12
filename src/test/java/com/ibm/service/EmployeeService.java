package com.ibm.service;

import com.ibm.dto.EmployeeResponse;

public interface EmployeeService {
    EmployeeResponse getEmployeeById(Long id);
}