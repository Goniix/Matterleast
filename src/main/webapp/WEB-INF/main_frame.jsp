<%@ page import="controller.AppFrame" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="utils.Paths" %>
<%@ page import="controller.Logout" %>
<%--<!DOCTYPE html>--%>
<%--<html>--%>
<%--<head>--%>
<%--    <title>Matterleast</title>--%>
<%--</head>--%>
<%--<body>--%>
<%--<div class="groupChats">--%>
<%--    <ul>--%>
<%--        <%=AppFrame.getGroupChatsHTML(session, request)%>--%>
<%--    </ul>--%>
<%--</div>--%>
<%--<div class="messageBox">--%>
<%--    <iframe src="${pageContext.request.contextPath}${Paths.MESSAGES_BOX}?gid=${param.get("gid")}" width="600" height="400"></iframe>--%>
<%--    <div class="inputBar">--%>
<%--        <form action="${pageContext.request.contextPath}${Paths.MESSAGES_BOX}?gid=${param.get("gid")}" method='post' id='inputBar'>--%>
<%--            <input type='text' name='message-content'>--%>
<%--            <button type="submit" class="pure-button pure-button-primary">Send</button>--%>
<%--        </form>--%>
<%--    </div>--%>
<%--</div>--%>
<%--</body>--%>
<%--</html>--%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="utf-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1" />
    <link href="${pageContext.request.contextPath}/css/bootstrap.css" rel="stylesheet" />
    <script src="${pageContext.request.contextPath}/js/bootstrap.bundle.js" defer></script>
    <script src="${pageContext.request.contextPath}/js/app_frame.js" defer></script>
    <link href="${pageContext.request.contextPath}/css/app.css" rel="stylesheet" />
    <title>Matterleast</title>
</head>
<body id="main-container" class="container-fluid text-left">
<div id="main-row" class="row">

    <div id="contacts-col" class="col-3 d-flex flex-column">
        <div class="dropdown">
            <button id="user-portrait" class="btn" type="button" data-bs-toggle="dropdown" aria-expanded="false">
                <img src="${pageContext.request.contextPath}/assets/jmlp.png" alt="lui">
                <!-- TODO portrait dynamique -->
            </button>
            <ul class="dropdown-menu">
                <li><a class="dropdown-item" href="${pageContext.request.contextPath}${Paths.USER_SETTINGS}">
                    <img src="${pageContext.request.contextPath}/assets/icons/black/settings_24dp_000000_FILL0_wght400_GRAD0_opsz24.svg"
                         alt="settings icon">
                    Settings</a></li>
                <li><a class="dropdown-item" href="${pageContext.request.contextPath}${Paths.LOGOUT}">
                    <img src="${pageContext.request.contextPath}/assets/icons/black/logout_24dp_000000_FILL0_wght400_GRAD0_opsz24.svg"
                         alt="logout icon">
                    Logout</a></li>
            </ul>
        </div>

        <div id="contacts-list" class="d-flex flex-column flex-grow-1 overflow-auto">
            <%=AppFrame.getGroupChatsHTML(session, request)%>
        </div>
    </div>

    <div id="messages-col" class="col-9 d-flex flex-column">
        <div id="title-container" class="round-box d-flex flex-row align-items-center justify-content-between">
            <p>Nom du Groupe/Ami</p>
            <%--
            <button type="button" class="btn round-box highlight-hover">
                <img src="${pageContext.request.contextPath}/assets/more_vert_24dp_E8EAED_FILL0_wght400_GRAD0_opsz24.svg"
                     alt="more">
            </button>
            --%>

            <div class="dropdown">
                <button type="button" class="btn round-box highlight-hover" data-bs-toggle="dropdown"
                        aria-expanded="false">
                    <img src="${pageContext.request.contextPath}/assets/more_vert_24dp_E8EAED_FILL0_wght400_GRAD0_opsz24.svg"
                         alt="more">
                </button>
                <ul class="dropdown-menu">
                    <li><a class="dropdown-item" href="#">
                        <img src="${pageContext.request.contextPath}/assets/icons/black/person_add_24dp_000000_FILL0_wght400_GRAD0_opsz24.svg"
                             alt="add friend icon">
                        Add friend</a></li>
                    <li><a class="dropdown-item" href="#">
                        <img src="${pageContext.request.contextPath}/assets/icons/black/edit_24dp_000000_FILL0_wght400_GRAD0_opsz24.svg"
                             alt="edit group icon">
                        Edit group</a></li>
                    <li><a class="dropdown-item" href="#">
                        <img src="${pageContext.request.contextPath}/assets/icons/black/hardware_24dp_000000_FILL0_wght400_GRAD0_opsz24.svg"
                             alt="ban user icon">
                        Ban user</a></li>
                    <li><a class="dropdown-item" href="#">
                        <img src="${pageContext.request.contextPath}/assets/icons/black/logout_24dp_000000_FILL0_wght400_GRAD0_opsz24.svg"
                             alt="quit group icon">
                        Quit group</a></li>
                </ul>
            </div>

        </div>
        <div id="messages-container" class="round-box flex-grow-1 d-flex flex-column">
            <div id="iframe-container" class="flex-grow-1 position-relative">
                <iframe name="messages-iframe"
                        src="${pageContext.request.contextPath}${Paths.MESSAGES_BOX}?gid=${param.get("gid")}"
                        style="height: 100%; width: 100%; position: absolute;"></iframe>
            </div>

            <!--Message Bar-->
            <form action="${pageContext.request.contextPath}${Paths.MESSAGES_BOX}?gid=${param.get("gid")}" method="post"
                  id="message-bar-container" class="d-flex flex-row align-items-center" target="messages-iframe" autocomplete="off">
                <!--Attach file button-->
                <input type="file" id="file-input" style="display: none" />
                <label for="file-input" id="file-button" class="btn round-box z-1 highlight-hover">
                    <img src="${pageContext.request.contextPath}/assets/attach_file_24dp_E8EAED_FILL0_wght400_GRAD0_opsz24.svg"
                         alt="Attach file" />
                </label>

                <!--Message input-->
                <input type="text" name="message-content" id="text-input" class="flex-grow-1"
                       placeholder="Écrivez un message" />

                <!--Send button-->
                <button type="submit" class="btn round-box highlight-hover" id="text-send">
                    <img src="${pageContext.request.contextPath}/assets/send_24dp_E8EAED_FILL0_wght400_GRAD0_opsz24.svg"
                         alt="send button" />
                </button>

            </form>
        </div>
    </div>
</div>
</body>
</html>
