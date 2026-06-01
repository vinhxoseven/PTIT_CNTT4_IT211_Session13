package re.exam.service;

import re.exam.dto.EmployeeRequestDTO;
import re.exam.exception.EmployeeNotFoundException;
import re.exam.model.Employee;
import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Slf4j
@Service
public class EmployeeService {

    private final List<Employee> employees = new ArrayList<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    @PostConstruct
    public void initData() {
        employees.add(new Employee(idCounter.getAndIncrement(), "Nguyen Van A", "Engineering", 15000000.0));
        employees.add(new Employee(idCounter.getAndIncrement(), "Tran Thi B", "Human Resources", 12000000.0));
        employees.add(new Employee(idCounter.getAndIncrement(), "Le Van C", "Finance", 13500000.0));
        employees.add(new Employee(idCounter.getAndIncrement(), "Pham Thi D", "Marketing", 11000000.0));
        employees.add(new Employee(idCounter.getAndIncrement(), "Hoang Van E", "Engineering", 18000000.0));
        log.info("Initialized {} sample employees", employees.size());
    }

    public List<Employee> findAll() {
        return employees;
    }

    public Employee findById(Long id) {
        return employees.stream()
                .filter(e -> e.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> {
                    log.warn("Employee not found with id: {}", id);
                    return new EmployeeNotFoundException(id);
                });
    }

    public Employee create(EmployeeRequestDTO dto) {
        Employee employee = new Employee();
        employee.setId(idCounter.getAndIncrement());
        employee.setFullName(dto.getFullName());
        employee.setDepartment(dto.getDepartment());
        employee.setSalary(dto.getSalary());
        employees.add(employee);
        log.info("Created employee: {} (ID: {})", employee.getFullName(), employee.getId());
        return employee;
    }

    public Employee update(Long id, EmployeeRequestDTO dto) {
        Employee employee = findById(id);
        employee.setFullName(dto.getFullName());
        employee.setDepartment(dto.getDepartment());
        employee.setSalary(dto.getSalary());
        log.info("Updated employee ID: {}", id);
        return employee;
    }

    public void delete(Long id) {
        Employee employee = findById(id);
        employees.remove(employee);
        log.info("Deleted employee ID: {}", id);
    }
}

