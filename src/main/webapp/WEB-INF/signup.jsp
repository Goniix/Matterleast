<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="utils.Paths" %>
<!DOCTYPE html>
<html>
<head>
    <%--////////////////////COPYPASTE BLOCK///////////////////////--%>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/purecss@3.0.0/build/pure-min.css"
          integrity="sha384-X38yfunGUhNzHpBaEBsWLO+A0HDYOQi8ufWDkZ0k9e0eXz/tH3II7uKZ9msv++Ls" crossorigin="anonymous">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <link href="${pageContext.request.contextPath}/css/default-style.css" rel="stylesheet" type="text/css">
    <%--///////////////////////////////////////////--%>
    <title>Register</title>
</head>
<body>
<h1>Signup</h1>
<form action="${pageContext.request.contextPath}${Paths.SIGNUP}" method="post" class="pure-form pure-form-stacked">
    <fieldset>
        <label for="uid">Username</label>
        <input type="text" id="uid" name="uid" placeholder="must be unique">

        <label for="password">Password</label>
        <input type="password" id="password" name="password" placeholder="must be strong">

        <label for="pseudo">Pseudo</label>
        <input type="text" id="pseudo" name="pseudo" placeholder="your display name">

        <label for="email">Email address</label>
        <input type="email" id="email" name="email" placeholder="a way to contact you">

        <button type="submit" class="pure-button pure-button-primary" id="signup-button">Signup</button>
    </fieldset>
</form>
</body>
</html>
