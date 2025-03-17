<%@ page import="utils.Paths" %>
<!DOCTYPE html>
<html>
<head>
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <link href="${pageContext.request.contextPath}/css/bootstrap.css" rel="stylesheet" />
    <link href="${pageContext.request.contextPath}/css/sign.css" rel="stylesheet" />
    <script src="${pageContext.request.contextPath}/js/bootstrap.bundle.js" defer></script>
    <script src="${pageContext.request.contextPath}/js/alert.js" defer></script>
    <link href="${pageContext.request.contextPath}/css/alert.css" rel="stylesheet" />


    <title>Register</title>
</head>
<body>
<div id="alertHolder"></div>
<div class="login-container sign">
    <h1 id="titleH1">Matterleast</h1>
    <h1>Signup</h1>
    <form action="${pageContext.request.contextPath}${Paths.SIGNUP}" method="post" class="mb-3" id="login-form">
        <label for="uid">Username</label>
        <input type="text" id="uid" name="uid" placeholder="must be unique" class="form-control">

        <label for="password">Password</label>
        <input type="password" id="password" name="password" placeholder="must be strong" class="form-control">

        <label for="pseudo">Pseudo</label>
        <input type="text" id="pseudo" name="pseudo" placeholder="your display name" class="form-control">

        <label for="email">Email address</label>
        <input type="email" id="email" name="email" placeholder="a way to contact you" class="form-control">

        <button type="submit" class="btn btn-primary round-box highlight-hover" id="signup-button">Signup</button>
        <a href="${pageContext.request.contextPath}${Paths.AUTH}" class="btn btn-primary round-box highlight-hover">back</a>
    </form>
</div>

</body>
</html>