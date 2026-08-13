package com.example.model;

public class Employee {
    private int id;
    private String name;
    private String department;
    private String email;
    private String role;
    private double salary;
    private String status;

    public Employee() {}

    public Employee(int id, String name, String department, String email,
                    String role, double salary, String status) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.email = email;
        this.role = role;
        this.salary = salary;
        this.status = status;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
