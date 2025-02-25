<%--
  Created by IntelliJ IDEA.
  User: sun28
  Date: 25/02/2025
  Time: 12:46
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="utils.Paths" %>
<%@ page import="pojo.User" %>
<html>
<head>
    <meta charset="utf-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1" />
    <link href="${pageContext.request.contextPath}/css/bootstrap.css" rel="stylesheet" />
    <script src="${pageContext.request.contextPath}/js/bootstrap.bundle.js" defer></script>
    <link href="${pageContext.request.contextPath}/css/app.css" rel="stylesheet" />
    <title>Matterleast</title>
</head>
<body>

<div>
    <div>
        <button id="user-portrait" class="btn" type="button" data-bs-toggle="dropdown" aria-expanded="false">
            <img src="${pageContext.request.contextPath}/assets/jmlp.png" alt="lui">
            <!-- TODO portrait dynamique -->
        </button>

        <form action="${pageContext.request.contextPath}${Paths.USER_SETTINGS}" method="post" class="pure-form pure-form-stacked login-form">
            <fieldset>
                <%User currentUser = (User) (request.getAttribute("user"));%>

                <label for="uid">UID :</label>
                <input id="uid" name="uid" value="<%=currentUser.getUid()%>" type="text"/>

                <label for="pseudo">Pseudo :</label>
                <input id="pseudo" name="pseudo" value="<%=currentUser.getPseudo()%>" type="text"/>

                <label for="email">Email :</label>
                <input id="email" name="email" value="<%=currentUser.getEmail()%>" type="text"/>

                <label for="password">Password :</label>
                <input id="password" name="password" value="<%=currentUser.getPassword()%>" type="text"/>

                <button type="submit" class="pure-button pure-button-primary" id="confirm-button">Confirm</button>
            </fieldset>
        </form>
    </div>

    <form action="${pageContext.request.contextPath}${Paths.AUTH}">
        <button type="submit" class="pure-button pure-button-primary">Retour</button>
    </form>
</div>

</body>
</html>
