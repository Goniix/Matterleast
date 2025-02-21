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
    <style>
        .login-form > fieldset {
            display: flex;
            flex-direction: column;
            align-items: center;

        }
        #login-button {
            width: 70%;
            margin: .25em 0;
        }
        #titleH1 {
            font-style: italic;
        }
    </style>

    <title>Login</title>
</head>
<body>

<h1 id="titleH1">MatterLeast</h1>
<form action="${pageContext.request.contextPath}${Paths.AUTH}" method="post" class="pure-form pure-form-stacked login-form">
    <fieldset>
        <label for="uid" hidden>Username:</label>
        <input id="uid" name="uid" placeholder="Username" type="text"/>

        <label for="password" hidden>Password:</label>
        <input placeholder="Password" id="password" name="password" type="password"/>

        <button type="submit" class="pure-button pure-button-primary" id="login-button">Login</button>
    </fieldset>
</form>

<form action="${pageContext.request.contextPath}${Paths.SIGNUP}">
    <button type="submit" class="pure-button pure-button-primary">New user?</button>
</form>

</body>
</html>