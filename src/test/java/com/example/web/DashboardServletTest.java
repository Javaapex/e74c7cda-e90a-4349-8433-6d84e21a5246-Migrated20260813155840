package com.example.web;

import com.example.service.EmployeeService;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.stubbing.OngoingStubbing;

import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class DashboardServletTest {

    @Mock
    private HttpServletRequest request;

    @Mock
    private HttpServletResponse response;

    @Mock
    private HttpSession session;

    @Mock
    private EmployeeService service;

    @InjectMocks
    private DashboardServlet servlet;

    @BeforeEach
    void setup() {
        when(request.getSession()).thenReturn(session);
        when(session.getAttribute("username")).thenReturn("testUser");
        when(service.getAll()).thenReturn(new ArrayList<>());
    }

    @Test
    void testDoGet_LoggedUser_RedirectsToLogin() throws ServletException, IOException {
        when(request.getContextPath()).thenReturn("/context");
        servlet.doGet(request, response);
        verify(response).sendRedirect("/context/login.jsp");
    }

    @Test
    void testDoGet_LoggedUser_ForwardsToDashboard() throws ServletException, IOException {
        when(request.getContextPath()).thenReturn("/context");
        servlet.doGet(request, response);
        verify(request).setAttribute("employees", any(List.class));
        verify(request).getRequestDispatcher("/dashboard.jsp");
        verify(request.getRequestDispatcher("/dashboard.jsp")).forward(request, response);
    }

    @Test
    void testDoGet_LoggedUser_ServiceReturnsEmptyList() throws ServletException, IOException {
        when(service.getAll()).thenReturn(new ArrayList<>());
        servlet.doGet(request, response);
        verify(request).setAttribute("employees", new ArrayList<>());
    }

    @Test
    void testDoGet_LoggedUser_ServiceReturnsNonEmptyList() throws ServletException, IOException {
        List<String> employees = new ArrayList<>();
        employees.add("Employee1");
        employees.add("Employee2");
        when(service.getAll()).thenReturn(employees);
        servlet.doGet(request, response);
        verify(request).setAttribute("employees", employees);
    }

    @Test
    void testDoGet_LoggedUser_ServiceThrowsException() throws ServletException, IOException {
        when(service.getAll()).thenThrow(new RuntimeException("Test exception"));
        assertThrows(RuntimeException.class, () -> servlet.doGet(request, response));
    }

    @Test
    void testDoGet_LoggedUser_ServiceReturnsNull() throws ServletException, IOException {
        when(service.getAll()).thenReturn(null);
        servlet.doGet(request, response);
        verify(request).setAttribute("employees", null);
    }
}