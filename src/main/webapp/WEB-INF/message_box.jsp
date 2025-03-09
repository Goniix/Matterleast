<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="controller.MessagesBox" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="utf-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1" />
    <link href="${pageContext.request.contextPath}/css/bootstrap.css" rel="stylesheet" />
    <script src="${pageContext.request.contextPath}/js/bootstrap.bundle.js" defer></script>
    <script src="${pageContext.request.contextPath}/js/messageBox.js" defer></script>

    <link href="${pageContext.request.contextPath}/css/messages.css" rel="stylesheet" />
    <title>Messages</title>
</head>

<body class="d-flex flex-column min-vh-100">
<div id="messages-scroll-container" class="d-flex flex-column flex-grow-1 overflow-auto justify-content-end">
    <%=MessagesBox.generateMessagesHTML(request, session)%>
</div>
</body>
</html>

