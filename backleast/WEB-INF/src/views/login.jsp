<!DOCTYPE html>
<html>
<head>
    <title>Login</title>
</head>
<body>

<form action="${pageContext.request.contextPath}/auth" method="post">
    <h1>Login</h1>

    <label for="uid">Username</label>
    <input type="text" id="uid" name="uid" placeholder="username">

    <label for="password">Password</label>
    <input type="password" id="password" name="password" placeholder="password">

    <input type="submit" value="Login">
</form>

</body>
</html>