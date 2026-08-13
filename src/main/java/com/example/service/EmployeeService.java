package com.example.service;

import java.util.ArrayList;
import java.util.List;
import com.example.model.Employee;

public class EmployeeService {
    private static final List<Employee> employees = new ArrayList<Employee>();

    static {
        employees.add(new Employee(1001, "Arun Kumar", "IT", "arun@example.com",
                "Software Engineer", 65000, "Active"));
        employees.add(new Employee(1002, "Divya Raj", "HR", "divya@example.com",
                "HR Executive", 52000, "Active"));
        employees.add(new Employee(1003, "Karthik S", "Finance", "karthik@example.com",
                "Accountant", 58000, "Active"));
        employees.add(new Employee(1004, "Meena P", "IT", "meena@example.com",
                "Senior Developer", 82000, "Inactive"));
    }

    public List<Employee> getAll() {
        return new ArrayList<Employee>(employees);
    }

    public Employee findById(int id) {
        for (Employee e : employees) {
            if (e.getId() == id) return e;
        }
        return null;
    }

    public void add(Employee employee) {
        employees.add(employee);
    }

    public void update(Employee updated) {
        Employee old = findById(updated.getId());
        if (old != null) {
            old.setName(updated.getName());
            old.setDepartment(updated.getDepartment());
            old.setEmail(updated.getEmail());
            old.setRole(updated.getRole());
            old.setSalary(updated.getSalary());
            old.setStatus(updated.getStatus());
        }
    }

    public void delete(int id) {
        Employee e = findById(id);
        if (e != null) employees.remove(e);
    }

    public int nextId() {
        int max = 1000;
        for (Employee e : employees) if (e.getId() > max) max = e.getId();
        return max + 1;
    }
}
