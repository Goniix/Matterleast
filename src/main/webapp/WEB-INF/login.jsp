<%@ page import="utils.Paths" %>
<%@ page import="utils.JspFormat" %>
<!DOCTYPE html>
<html>
<head>
    <%=JspFormat.MATERIAL_IMPORT%>
    <title>Login</title>
</head>
<body>

<form action="${pageContext.request.contextPath}${Paths.AUTH}" method="post">
    <h1>Login</h1>

    <label for="uid">Username</label>
    <input type="text" id="uid" name="uid" placeholder="username">

    <label for="password">Password</label>
    <input type="password" id="password" name="password" placeholder="password">

    <input type="submit" value="Login">
</form>
<a href="${pageContext.request.contextPath}${Paths.SIGNUP}">New user?</a>

</body>
</html>