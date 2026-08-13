<%@ page contentType="text/html;charset=UTF-8" %>
<html><head><title>Edit Employee</title><link rel="stylesheet" href="css/style.css"></head>
<body><div class="nav"><b>Employee Portal</b><span><a href="employees">Employees</a></span></div>
<div class="container"><div class="card"><h1>Edit Employee</h1>
<form method="post" action="employees">
<input type="hidden" name="action" value="update"><input type="hidden" name="id" value="${employee.id}">
<label>Name</label><input name="name" value="${employee.name}" required>
<label>Department</label><input name="department" value="${employee.department}" required>
<label>Role</label><input name="role" value="${employee.role}" required>
<label>Email</label><input type="email" name="email" value="${employee.email}" required>
<label>Salary</label><input type="number" step="0.01" name="salary" value="${employee.salary}" required>
<label>Status</label><select name="status"><option ${employee.status == 'Active' ? 'selected' : ''}>Active</option><option ${employee.status == 'Inactive' ? 'selected' : ''}>Inactive</option></select>
<button type="submit">Update Employee</button> <a class="button secondary" href="employees">Cancel</a>
</form></div></div></body></html>
