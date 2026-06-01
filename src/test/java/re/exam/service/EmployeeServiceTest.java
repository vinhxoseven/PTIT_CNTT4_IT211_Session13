package re.exam.service;

import re.exam.dto.EmployeeRequestDTO;
import re.exam.exception.EmployeeNotFoundException;
import re.exam.model.Employee;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class EmployeeServiceTest {

    private EmployeeService service;

    @BeforeEach
    void setUp() {
        service = new EmployeeService();
        service.initData();
    }

    @Test
    @DisplayName("1. getAllEmployees_ReturnList")
    void getAllEmployees_ReturnList() {
        assertThat(service.findAll()).isNotEmpty().hasSize(5);
    }

    @Test
    @DisplayName("2. getById_Found")
    void getById_Found() {
        Employee found = service.findById(1L);
        assertThat(found.getFullName()).isEqualTo("Nguyen Van A");
        assertThat(found.getDepartment()).isEqualTo("Engineering");
    }

    @Test
    @DisplayName("3. getById_NotFound_ThrowException")
    void getById_NotFound_ThrowException() {
        assertThatThrownBy(() -> service.findById(999L))
                .isInstanceOf(EmployeeNotFoundException.class)
                .hasMessageContaining("Employee not found");
    }

    @Test
    @DisplayName("4. addEmployee_Success")
    void addEmployee_Success() {
        EmployeeRequestDTO dto = new EmployeeRequestDTO("New Employee", "IT", 20000000.0);
        Employee created = service.create(dto);

        assertThat(created.getId()).isNotNull();
        assertThat(created.getFullName()).isEqualTo("New Employee");
        assertThat(service.findAll()).hasSize(6);
    }

    @Test
    @DisplayName("5. deleteEmployee_RemovesCorrectElement")
    void deleteEmployee_RemovesCorrectElement() {
        service.delete(1L);
        assertThat(service.findAll()).hasSize(4);
        assertThatThrownBy(() -> service.findById(1L))
                .isInstanceOf(EmployeeNotFoundException.class);
    }
}
