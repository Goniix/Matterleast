<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <title>Register</title>
</head>
<body>
<form action="${pageContext.request.contextPath}/register" method="post">
    <h1>Signup new user</h1>

    <label for="uid">Username</label>
    <input type="text" id="uid" name="uid" placeholder="username">

    <label for="password">Password</label>
    <input type="password" id="password" name="password" placeholder="password">

    <input type="submit" value="Signup">
</form>
</body>
</html>
