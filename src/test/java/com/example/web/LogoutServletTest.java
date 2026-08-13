package com.example.web;

import com.example.model.Log;
import jakarta.servlet.ServletException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
public class LogoutServletTest {

    @Mock
    private HttpServletRequest request;

    @Mock
    private HttpServletResponse response;

    private LogoutServlet logoutServlet;

    @BeforeEach
    public void setup() {
        logoutServlet = new LogoutServlet();
    }

    @Test
    public void testDoGet_InvalidatesSession() throws ServletException, IOException {
        // Given
        when(request.getSession()).thenReturn(mock(HttpSession.class));

        // When
        logoutServlet.doGet(request, response);

        // Then
        verify(request.getSession()).invalidate();
    }

    @Test
    public void testDoGet_RedirectsToLogin() throws ServletException, IOException {
        // Given
        when(request.getContextPath()).thenReturn("/context");
        when(response.sendRedirect(anyString())).thenReturn(null);

        // When
        logoutServlet.doGet(request, response);

        // Then
        verify(response).sendRedirect("/context/login.jsp");
    }

    @Test
    public void testDoGet_ThrowsIOException() throws ServletException {
        // Given
        when(request.getSession()).thenThrow(IOException.class);

        // When
        assertThrows(IOException.class, () -> logoutServlet.doGet(request, response));

        // Then
        verify(request.getSession()).throwException(IOException.class);
    }

    @Test
    public void testDoGet_ThrowsServletException() throws IOException {
        // Given
        when(request.getContextPath()).thenThrow(ServletException.class);

        // When
        assertThrows(ServletException.class, () -> logoutServlet.doGet(request, response));

        // Then
        verify(request.getContextPath()).throwException(ServletException.class);
    }
}