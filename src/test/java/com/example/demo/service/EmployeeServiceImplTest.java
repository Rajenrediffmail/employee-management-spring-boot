package com.example.demo.service;

import com.example.demo.dto.request.EmployeeRequest;
import com.example.demo.entity.Employee;
import com.example.demo.mapper.EmployeeMapper;
import com.example.demo.repository.EmployeeRepository;
import com.example.demo.service.impl.EmployeeServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceImplTest {
    @Mock EmployeeRepository repository;
    @Mock EmployeeMapper mapper;
    @InjectMocks EmployeeServiceImpl service;

    @Test
    void createShouldSaveEmployee() {
        EmployeeRequest request = new EmployeeRequest(
                "Raj", "Waghmare", "raj@example.com", "9876543210",
                "IT", new BigDecimal("50000"), LocalDate.now());

        Employee entity = Employee.builder().id(1L).build();
        Employee saved = Employee.builder().id(1L).build();

        when(repository.existsByEmailIgnoreCase(request.email())).thenReturn(false);
        when(mapper.toEntity(request)).thenReturn(entity);
        when(repository.save(entity)).thenReturn(saved);

        service.create(request);

        verify(repository).save(entity);
        verify(mapper).toResponse(saved);
    }
}
