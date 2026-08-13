<%@ page contentType="text/html;charset=UTF-8" %>
<html><head><title>Login</title><link rel="stylesheet" href="css/style.css"></head>
<body class="center">
<div class="card">
<h1>Employee Management</h1>
<h2>Sign In</h2>
<% if (request.getAttribute("error") != null) { %>
<div class="error"><%= request.getAttribute("error") %></div>
<% } %>
<form method="post" action="login">
<label>Username</label><input name="username" required>
<label>Password</label><input type="password" name="password" required>
<button type="submit">Login</button>
</form>
<p class="hint">Demo: admin / admin123</p>
</div></body></html>
