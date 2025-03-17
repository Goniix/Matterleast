<%@ page import="utils.Paths" %>
<!DOCTYPE html>
<html>
<head>
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <link href="${pageContext.request.contextPath}/css/bootstrap.css" rel="stylesheet" />
    <link href="${pageContext.request.contextPath}/css/sign.css" rel="stylesheet" />
    <script src="${pageContext.request.contextPath}/js/bootstrap.bundle.js" defer></script>
    <script src="${pageContext.request.contextPath}/js/alert.js" defer></script>

    <title>Login</title>
</head>
<body>
<div id="alertHolder"></div>
<div class="login-container">
    <h1 id="titleH1">MatterLeast</h1>
    <form action="${pageContext.request.contextPath}${Paths.AUTH}" method="post" class="mb-3" id="login-form">
            <label for="uid" hidden>Username:</label>
            <input id="uid" name="uid" placeholder="Username" type="text" class="form-control"/>

            <label for="password" hidden>Password:</label>
            <input placeholder="Password" id="password" name="password" type="password" class="form-control"/>

            <button type="submit" class="btn btn-primary round-box highlight-hover" id="login-button">Login</button>

    </form>

    <form action="${pageContext.request.contextPath}${Paths.SIGNUP}" class="d-flex flex-row justify-content-center">
        <button type="submit" class="btn btn-primary round-box highlight-hover">New user?</button>
    </form>
</div>

</body>
</html>