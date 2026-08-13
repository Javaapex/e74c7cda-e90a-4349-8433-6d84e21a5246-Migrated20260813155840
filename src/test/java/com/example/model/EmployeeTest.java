package com.example.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class EmployeeTest {

    @Mock
    private Employee employee;

    @InjectMocks
    private Employee employeeInstance;

    @BeforeEach
    void setup() {
        employeeInstance = new Employee();
    }

    @Test
    void testConstructorWithValidInput() {
        employeeInstance = new Employee(1, "John Doe", "Sales", "john.doe@example.com", "Manager", 50000.0, "Active");
        assertEquals(1, employeeInstance.getId());
        assertEquals("John Doe", employeeInstance.getName());
        assertEquals("Sales", employeeInstance.getDepartment());
        assertEquals("john.doe@example.com", employeeInstance.getEmail());
        assertEquals("Manager", employeeInstance.getRole());
        assertEquals(50000.0, employeeInstance.getSalary());
        assertEquals("Active", employeeInstance.getStatus());
    }

    @Test
    void testConstructorWithNullInput() {
        assertThrows(NullPointerException.class, () -> new Employee(null, "John Doe", "Sales", "john.doe@example.com", "Manager", 50000.0, "Active"));
    }

    @Test
    void testGetId() {
        employeeInstance.setId(1);
        assertEquals(1, employeeInstance.getId());
    }

    @Test
    void testSetId() {
        employeeInstance.setId(1);
        assertEquals(1, employeeInstance.getId());
    }

    @Test
    void testGetName() {
        employeeInstance.setName("John Doe");
        assertEquals("John Doe", employeeInstance.getName());
    }

    @Test
    void testSetName() {
        employeeInstance.setName("John Doe");
        assertEquals("John Doe", employeeInstance.getName());
    }

    @Test
    void testGetDepartment() {
        employeeInstance.setDepartment("Sales");
        assertEquals("Sales", employeeInstance.getDepartment());
    }

    @Test
    void testSetDepartment() {
        employeeInstance.setDepartment("Sales");
        assertEquals("Sales", employeeInstance.getDepartment());
    }

    @Test
    void testGetEmail() {
        employeeInstance.setEmail("john.doe@example.com");
        assertEquals("john.doe@example.com", employeeInstance.getEmail());
    }

    @Test
    void testSetEmail() {
        employeeInstance.setEmail("john.doe@example.com");
        assertEquals("john.doe@example.com", employeeInstance.getEmail());
    }

    @Test
    void testGetRole() {
        employeeInstance.setRole("Manager");
        assertEquals("Manager", employeeInstance.getRole());
    }

    @Test
    void testSetRole() {
        employeeInstance.setRole("Manager");
        assertEquals("Manager", employeeInstance.getRole());
    }

    @Test
    void testGetSalary() {
        employeeInstance.setSalary(50000.0);
        assertEquals(50000.0, employeeInstance.getSalary());
    }

    @Test
    void testSetSalary() {
        employeeInstance.setSalary(50000.0);
        assertEquals(50000.0, employeeInstance.getSalary());
    }

    @Test
    void testGetStatus() {
        employeeInstance.setStatus("Active");
        assertEquals("Active", employeeInstance.getStatus());
    }

    @Test
    void testSetStatus() {
        employeeInstance.setStatus("Active");
        assertEquals("Active", employeeInstance.getStatus());
    }
}