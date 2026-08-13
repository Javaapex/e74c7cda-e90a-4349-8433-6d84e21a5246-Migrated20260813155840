<%@ page contentType="text/html;charset=UTF-8" %>
<html><head><title>Add Employee</title><link rel="stylesheet" href="css/style.css"></head>
<body><div class="nav"><b>Employee Portal</b><span><a href="employees">Employees</a></span></div>
<div class="container"><div class="card"><h1>Add Employee</h1>
<form method="post" action="employees">
<input type="hidden" name="action" value="add">
<label>Name</label><input name="name" required>
<label>Department</label><input name="department" required>
<label>Role</label><input name="role" required>
<label>Email</label><input type="email" name="email" required>
<label>Salary</label><input type="number" step="0.01" name="salary" required>
<label>Status</label><select name="status"><option>Active</option><option>Inactive</option></select>
<button type="submit">Save Employee</button> <a class="button secondary" href="employees">Cancel</a>
</form></div></div></body></html>
