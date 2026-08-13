package com.example.web;

import com.example.model.Employee;
import com.example.service.EmployeeService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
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
public class EmployeeServletTest {

    @Mock
    private HttpServletRequest request;

    @Mock
    private HttpServletResponse response;

    @Mock
    private EmployeeService service;

    @InjectMocks
    private EmployeeServlet servlet;

    @BeforeEach
    public void setup() {
        when(request.getParameter("action")).thenReturn("new");
        when(request.getParameter("id")).thenReturn("1");
        when(request.getParameter("name")).thenReturn("John Doe");
        when(request.getParameter("department")).thenReturn("HR");
        when(request.getParameter("email")).thenReturn("john.doe@example.com");
        when(request.getParameter("role")).thenReturn("Manager");
        when(request.getParameter("salary")).thenReturn("50000");
        when(request.getParameter("status")).thenReturn("Active");
    }

    @Test
    public void testDoGet_NewEmployee() throws ServletException, IOException {
        servlet.doGet(request, response);
        assertEquals("/add-employee.jsp", request.getRequestDispatcher().getPath());
    }

    @Test
    public void testDoGet_EditEmployee() throws ServletException, IOException {
        when(request.getParameter("action")).thenReturn("edit");
        servlet.doGet(request, response);
        Employee employee = (Employee) request.getAttribute("employee");
        assertEquals("John Doe", employee.getName());
    }

    @Test
    public void testDoGet_DeleteEmployee() throws ServletException, IOException {
        when(request.getParameter("action")).thenReturn("delete");
        servlet.doGet(request, response);
        assertEquals("/employees", response.sendRedirect());
    }

    @Test
    public void testDoGet_GetAllEmployees() throws ServletException, IOException {
        when(request.getParameter("action")).thenReturn("");
        servlet.doGet(request, response);
        assertEquals("/employees.jsp", request.getRequestDispatcher().getPath());
    }

    @Test
    public void testDoPost_UpdateEmployee() throws ServletException, IOException {
        when(request.getParameter("action")).thenReturn("update");
        servlet.doPost(request, response);
        Employee employee = new Employee();
        employee.setId(1);
        employee.setName("John Doe");
        employee.setDepartment("HR");
        employee.setEmail("john.doe@example.com");
        employee.setRole("Manager");
        employee.setSalary(50000);
        employee.setStatus("Active");
        service.update(employee);
    }

    @Test
    public void testDoPost_AddNewEmployee() throws ServletException, IOException {
        when(request.getParameter("action")).thenReturn("add");
        servlet.doPost(request, response);
        Employee employee = new Employee();
        employee.setId(2);
        employee.setName("Jane Doe");
        employee.setDepartment("Marketing");
        employee.setEmail("jane.doe@example.com");
        employee.setRole("Marketing Manager");
        employee.setSalary(60000);
        employee.setStatus("Active");
        service.add(employee);
    }

    @Test
    public void testDoPost_NullAction() throws ServletException, IOException {
        when(request.getParameter("action")).thenReturn(null);
        assertThrows(NullPointerException.class, () -> servlet.doPost(request, response));
    }

    @Test
    public void testDoPost_NullId() throws ServletException, IOException {
        when(request.getParameter("id")).thenReturn(null);
        assertThrows(NumberFormatException.class, () -> servlet.doPost(request, response));
    }
}