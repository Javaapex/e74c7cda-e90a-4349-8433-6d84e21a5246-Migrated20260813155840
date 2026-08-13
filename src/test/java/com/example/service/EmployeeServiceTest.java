package com.example.service;

import com.example.model.Employee;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class EmployeeServiceTest {

    @Mock
    private Employee employee;

    @InjectMocks
    private EmployeeService employeeService;

    @BeforeEach
    void setup() {
        employeeService = new EmployeeService();
    }

    @Test
    void getAll_ReturnsAllEmployees() {
        List<Employee> result = employeeService.getAll();
        assertThat(result).isNotNull();
        assertThat(result.size()).isEqualTo(4);
    }

    @Test
    void getAll_ReturnsEmptyList_WhenNoEmployees() {
        // Clear employees list
        employeeService.employees.clear();
        List<Employee> result = employeeService.getAll();
        assertThat(result).isNotNull();
        assertThat(result.size()).isEqualTo(0);
    }

    @Test
    void findById_ReturnsEmployee_WhenFound() {
        Employee result = employeeService.findById(1001);
        assertThat(result).isNotNull();
        assertThat(result.getId()).isEqualTo(1001);
    }

    @Test
    void findById_ReturnsNull_WhenNotFound() {
        Employee result = employeeService.findById(9999);
        assertThat(result).isNull();
    }

    @Test
    void add_AddsEmployee() {
        employeeService.add(employee);
        assertThat(employeeService.employees.size()).isEqualTo(5);
    }

    @Test
    void add_ThrowsNullPointerException_WhenNullEmployee() {
        assertThrows(NullPointerException.class, () -> employeeService.add(null));
    }

    @Test
    void update_UpdatesEmployee() {
        Employee updated = new Employee(1001, "Arun Kumar Updated", "IT", "arun@example.com", "Software Engineer", 65000, "Active");
        employeeService.update(updated);
        Employee result = employeeService.findById(1001);
        assertThat(result).isNotNull();
        assertThat(result.getName()).isEqualTo(updated.getName());
    }

    @Test
    void update_DoesNotUpdateEmployee_WhenNotFound() {
        Employee updated = new Employee(9999, "Arun Kumar Updated", "IT", "arun@example.com", "Software Engineer", 65000, "Active");
        employeeService.update(updated);
        Employee result = employeeService.findById(9999);
        assertThat(result).isNull();
    }

    @Test
    void delete_RemovesEmployee() {
        employeeService.delete(1001);
        assertThat(employeeService.employees.size()).isEqualTo(3);
    }

    @Test
    void delete_DoesNotRemoveEmployee_WhenNotFound() {
        employeeService.delete(9999);
        assertThat(employeeService.employees.size()).isEqualTo(4);
    }

    @Test
    void nextId_ReturnsNextId() {
        int result = employeeService.nextId();
        assertThat(result).isEqualTo(1004);
    }

    @Test
    void nextId_ReturnsNextId_WhenMaxIdIncreased() {
        // Clear employees list
        employeeService.employees.clear();
        employeeService.employees.add(new Employee(1000, "Arun Kumar", "IT", "arun@example.com", "Software Engineer", 65000, "Active"));
        int result = employeeService.nextId();
        assertThat(result).isEqualTo(1001);
    }
}