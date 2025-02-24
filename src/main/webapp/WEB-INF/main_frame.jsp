<%--
  Created by IntelliJ IDEA.
  User: drago
  Date: 19/02/2025
  Time: 14:03
  To change this template use File | Settings | File Templates.
--%>
<%@ page import="controller.AppFrame" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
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
    <title>Matterleast</title>
</head>
<body>
<div class="groupChats">
    <ul>
        <%=AppFrame.getGroupChatsHTML(session, request)%>
    </ul>
</div>
<div class="messageBox">
    <iframe src="${pageContext.request.contextPath}${Paths.MESSAGES_BOX}?gid=${param.get("gid")}" width="600" height="400"></iframe>
    <div class="inputBar">
        <form action="${pageContext.request.contextPath}${Paths.MESSAGES_BOX}?gid=${param.get("gid")}" method='post' id='inputBar'>
            <input type='text' name='message-content'>
            <button type="submit" class="pure-button pure-button-primary">Send</button>
        </form>
    </div>
</div>
</body>
</html>
