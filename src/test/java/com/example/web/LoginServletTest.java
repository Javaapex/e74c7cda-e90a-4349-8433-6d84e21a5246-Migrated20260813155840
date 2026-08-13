package com.example.web;

import com.example.model.Log;
import jakarta.servlet.ServletException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.stubbing.Answer;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class LoginServletTest {

    @Mock
    private HttpServletRequest request;

    @Mock
    private HttpServletResponse response;

    @InjectMocks
    private LoginServlet loginServlet;

    @BeforeEach
    void setup() {
        when(request.getParameter("username")).thenReturn("admin");
        when(request.getParameter("password")).thenReturn("admin123");
    }

    @Test
    void testValidLogin() throws ServletException, IOException {
        loginServlet.doPost(request, response);
        verify(request).getSession().setAttribute(anyString(), anyString());
        verify(response).sendRedirect(anyString());
    }

    @Test
    void testInvalidLogin() throws ServletException, IOException {
        when(request.getParameter("username")).thenReturn("invalid");
        loginServlet.doPost(request, response);
        verify(request).setAttribute(anyString(), anyString());
        verify(request).getRequestDispatcher(anyString()).forward(request, response);
    }

    @Test
    void testNullUsername() throws ServletException, IOException {
        when(request.getParameter("username")).thenReturn(null);
        assertThrows(NullPointerException.class, () -> loginServlet.doPost(request, response));
    }

    @Test
    void testNullPassword() throws ServletException, IOException {
        when(request.getParameter("password")).thenReturn(null);
        assertThrows(NullPointerException.class, () -> loginServlet.doPost(request, response));
    }

    @Test
    void testEmptyUsername() throws ServletException, IOException {
        when(request.getParameter("username")).thenReturn("");
        loginServlet.doPost(request, response);
        verify(request).setAttribute(anyString(), anyString());
        verify(request).getRequestDispatcher(anyString()).forward(request, response);
    }

    @Test
    void testEmptyPassword() throws ServletException, IOException {
        when(request.getParameter("password")).thenReturn("");
        loginServlet.doPost(request, response);
        verify(request).setAttribute(anyString(), anyString());
        verify(request).getRequestDispatcher(anyString()).forward(request, response);
    }
}