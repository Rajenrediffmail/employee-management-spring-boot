package com.example.demo.controller;

import com.example.demo.dto.request.EmployeeRequest;
import com.example.demo.dto.response.EmployeeResponse;
import com.example.demo.service.EmployeeService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EmployeeControllerTest {
    @Mock EmployeeService service;
    @InjectMocks EmployeeController controller;

    @Test
    void createShouldReturnCreated() {
        EmployeeResponse response = new EmployeeResponse(1L, "Raj", "Waghmare",
                "raj@example.com", "9876543210", "IT", new BigDecimal("50000"),
                LocalDate.now(), null, null);

        when(service.create(any(EmployeeRequest.class))).thenReturn(response);

        var request = new EmployeeRequest("Raj", "Waghmare", "raj@example.com",
                "9876543210", "IT", new BigDecimal("50000"), LocalDate.now());

        ResponseEntity<?> result = controller.create(request);

        assertEquals(201, result.getStatusCode().value());
    }
}
