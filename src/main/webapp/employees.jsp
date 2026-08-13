<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html><head><title>Employees</title><link rel="stylesheet" href="css/style.css"></head>
<body>
<div class="nav"><b>Employee Portal</b><span><a href="dashboard">Dashboard</a> | <a href="logout">Logout</a></span></div>
<div class="container"><h1>Employee Directory</h1>
<a class="button" href="employees?action=new">+ Add Employee</a>
<table><tr><th>ID</th><th>Name</th><th>Department</th><th>Role</th><th>Email</th><th>Salary</th><th>Status</th><th>Actions</th></tr>
<c:forEach var="e" items="${employees}">
<tr><td>${e.id}</td><td>${e.name}</td><td>${e.department}</td><td>${e.role}</td><td>${e.email}</td><td>${e.salary}</td><td>${e.status}</td>
<td><a href="employees?action=edit&id=${e.id}">Edit</a> | <a href="employees?action=delete&id=${e.id}" onclick="return confirm('Delete employee?')">Delete</a></td></tr>
</c:forEach></table>
</div></body></html>
