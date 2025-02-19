<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="utils.Paths" %>
<html>
<head>
    <title>Register</title>
</head>
<body>
<form action="${pageContext.request.contextPath}${Paths.SIGNUP}" method="post">
    <h1>Signup new user</h1>

    <label for="uid">Username</label>
    <input type="text" id="uid" name="uid" placeholder="must be unique">

    <label for="password">Password</label>
    <input type="password" id="password" name="password" placeholder="must be strong">

    <label for="pseudo">Pseudo</label>
    <input type="text" id="pseudo" name="pseudo" placeholder="your display name">

    <label for="email">Email address</label>
    <input type="email" id="email" name="email" placeholder="a way to contact you">

    <input type="submit" value="Signup">
</form>
</body>
</html>
