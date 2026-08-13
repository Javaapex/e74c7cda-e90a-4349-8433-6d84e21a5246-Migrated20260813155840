package com.example.web;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import com.example.service.EmployeeService;

@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {
    private EmployeeService service = new EmployeeService();

    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        if (req.getSession().getAttribute("username") == null) {
            resp.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }
        req.setAttribute("employees", service.getAll());
        req.getRequestDispatcher("/dashboard.jsp").forward(req, resp);
    }
}
