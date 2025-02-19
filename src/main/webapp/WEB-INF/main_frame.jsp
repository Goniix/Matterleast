<%--
  Created by IntelliJ IDEA.
  User: drago
  Date: 19/02/2025
  Time: 14:03
  To change this template use File | Settings | File Templates.
--%>
<%@ page import="controller.AppFrame" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Matterleast</title>
</head>
<body>
  <div class="groupChats">
      <ul>
        <%=AppFrame.getGroupChatsHTML(session)%>
      </ul>
  </div>
</body>
</html>
