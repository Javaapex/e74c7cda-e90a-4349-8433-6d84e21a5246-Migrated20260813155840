<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html><head><title>Dashboard</title><link rel="stylesheet" href="css/style.css"></head>
<body>
<div class="nav"><b>Employee Portal</b><span>Welcome, ${sessionScope.username} | <a href="logout">Logout</a></span></div>
<div class="container"><h1>Dashboard</h1>
<div class="grid">
<div class="stat"><b>${employees.size()}</b><span>Total Employees</span></div>
<div class="stat"><b>3</b><span>Departments</span></div>
<div class="stat"><b>75%</b><span>Active Rate</span></div>
</div>
<h2>Quick Actions</h2>
<a class="button" href="employees">Manage Employees</a>
<a class="button" href="employees?action=new">Add Employee</a>
</div></body></html>
