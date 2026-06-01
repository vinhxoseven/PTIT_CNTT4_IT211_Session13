package re.exam.controller;

import re.exam.dto.EmployeeRequestDTO;
import re.exam.exception.EmployeeNotFoundException;
import re.exam.model.Employee;
import re.exam.service.EmployeeService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(EmployeeController.class)
class EmployeeControllerTest {

    @Autowired private MockMvc mockMvc;
    @MockBean private EmployeeService employeeService;
    @Autowired private ObjectMapper objectMapper;

    @Test
    @DisplayName("1. GET /api/employees → 200 + JSON list")
    void getAll_Returns200() throws Exception {
        when(employeeService.findAll()).thenReturn(
                List.of(new Employee(1L, "Nguyen Van A", "Engineering", 15000000.0)));

        mockMvc.perform(get("/api/employees"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].fullName").value("Nguyen Van A"))
                .andExpect(jsonPath("$[0].department").value("Engineering"));
    }

    @Test
    @DisplayName("2. GET /api/employees/1 → 200")
    void getById_Found_Returns200() throws Exception {
        when(employeeService.findById(1L)).thenReturn(
                new Employee(1L, "Nguyen Van A", "Engineering", 15000000.0));

        mockMvc.perform(get("/api/employees/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.fullName").value("Nguyen Van A"))
                .andExpect(jsonPath("$.salary").value(15000000.0));
    }

    @Test
    @DisplayName("3. GET /api/employees/999 → 404")
    void getById_NotFound_Returns404() throws Exception {
        when(employeeService.findById(999L)).thenThrow(new EmployeeNotFoundException(999L));

        mockMvc.perform(get("/api/employees/999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error").value("Employee not found with id: 999"));
    }

    @Test
    @DisplayName("4. POST /api/employees → 201")
    void create_Returns201() throws Exception {
        Employee saved = new Employee(6L, "Nguyen Van F", "IT", 20000000.0);
        when(employeeService.create(any(EmployeeRequestDTO.class))).thenReturn(saved);

        mockMvc.perform(post("/api/employees")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(
                                new EmployeeRequestDTO("Nguyen Van F", "IT", 20000000.0))))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(6))
                .andExpect(jsonPath("$.fullName").value("Nguyen Van F"));
    }
}
