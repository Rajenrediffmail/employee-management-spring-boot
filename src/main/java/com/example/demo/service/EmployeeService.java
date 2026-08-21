package com.example.demo.service;

import com.example.demo.dto.request.EmployeeRequest;
import com.example.demo.dto.response.EmployeeResponse;
import org.springframework.data.domain.Page;

public interface EmployeeService {
    EmployeeResponse create(EmployeeRequest request);
    Page<EmployeeResponse> getAll(int page, int size, String sortBy, String direction);
    Page<EmployeeResponse> search(String name, int page, int size, String sortBy, String direction);
    EmployeeResponse getById(Long id);
    EmployeeResponse update(Long id, EmployeeRequest request);
    void delete(Long id);
}
