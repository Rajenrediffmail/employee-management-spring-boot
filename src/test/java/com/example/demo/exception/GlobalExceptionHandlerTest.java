package com.example.demo.exception;

import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockHttpServletRequest;
import static org.junit.jupiter.api.Assertions.*;

class GlobalExceptionHandlerTest {
    @Test
    void shouldHandleNotFound() {
        var handler = new GlobalExceptionHandler();
        var request = new MockHttpServletRequest("GET", "/api/employees/10");

        var response = handler.handleNotFound(
                new ResourceNotFoundException("Employee with id 10 not found"), request);

        assertEquals(404, response.getStatusCode().value());
        assertEquals("Resource Not Found", response.getBody().error());
    }
}
