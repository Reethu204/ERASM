package com.erasm.service;

import java.util.List;

import com.erasm.dto.request.EmployeeRequest;
import com.erasm.dto.response.EmployeeResponse;

public interface EmployeeService {

    EmployeeResponse addEmployee(EmployeeRequest request);

    EmployeeResponse updateEmployee(Long employeeId, EmployeeRequest request);

    void deleteEmployee(Long employeeId);

    EmployeeResponse getEmployeeById(Long employeeId);

    List<EmployeeResponse> getAllEmployees();

}