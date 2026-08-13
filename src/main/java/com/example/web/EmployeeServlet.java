package com.example.web;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import com.example.model.Employee;
import com.example.service.EmployeeService;

@WebServlet("/employees")
public class EmployeeServlet extends HttpServlet {
    private EmployeeService service = new EmployeeService();

    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String action = req.getParameter("action");

        if ("new".equals(action)) {
            req.getRequestDispatcher("/add-employee.jsp").forward(req, resp);
        } else if ("edit".equals(action)) {
            Employee e = service.findById(Integer.parseInt(req.getParameter("id")));
            req.setAttribute("employee", e);
            req.getRequestDispatcher("/edit-employee.jsp").forward(req, resp);
        } else if ("delete".equals(action)) {
            service.delete(Integer.parseInt(req.getParameter("id")));
            resp.sendRedirect(req.getContextPath() + "/employees");
        } else {
            req.setAttribute("employees", service.getAll());
            req.getRequestDispatcher("/employees.jsp").forward(req, resp);
        }
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String action = req.getParameter("action");
        Employee e = new Employee(
            parseInt(req.getParameter("id")),
            req.getParameter("name"),
            req.getParameter("department"),
            req.getParameter("email"),
            req.getParameter("role"),
            Double.parseDouble(req.getParameter("salary")),
            req.getParameter("status")
        );

        if ("update".equals(action)) service.update(e);
        else {
            e.setId(service.nextId());
            service.add(e);
        }
        resp.sendRedirect(req.getContextPath() + "/employees");
    }

    private int parseInt(String value) {
        try { return Integer.parseInt(value); }
        catch (Exception e) { // TODO: Consider catching specific exception types return 0; }
    }
}
