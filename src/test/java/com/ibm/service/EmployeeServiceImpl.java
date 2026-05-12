package com.ibm.service;

import com.ibm.dto.DepartmentDTO;
import com.ibm.dto.EmployeeResponse;
import com.ibm.model.Employee;
import com.ibm.repository.EmployeeRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final WebClient webClient;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository,
                               WebClient webClient) {
        this.employeeRepository = employeeRepository;
        this.webClient = webClient;
    }

    @Override
    public EmployeeResponse getEmployeeById(Long id) {

        // 1. Get employee from DB
        Employee emp = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        // 2. Call Department Service
        DepartmentDTO dept = webClient.get()
                .uri("http://localhost:1234/departments/" + emp.getDepartmentId())
                .retrieve()
                .bodyToMono(DepartmentDTO.class)
                .block();

        // 3. Combine response
        EmployeeResponse response = new EmployeeResponse();
        response.setId(id);
        response.setFirstName(emp.getFirstName());
        response.setLastName(emp.getLastName());
        response.setEmail(emp.getEmail());
        response.setDepartment(dept);

        return response;
    }
}