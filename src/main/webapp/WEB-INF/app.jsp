<%@ page import="controller.AppFrame" %>
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="utils.Paths" %>
<%@ page import="pojo.User" %>
<%@ page import="pojo.GroupChat" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="utf-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1" />
    <link href="${pageContext.request.contextPath}/css/bootstrap.css" rel="stylesheet" />
    <script src="${pageContext.request.contextPath}/js/bootstrap.bundle.js" defer></script>
    <script src="${pageContext.request.contextPath}/js/app_frame.js" defer></script>
    <link href="${pageContext.request.contextPath}/css/app.css" rel="stylesheet" />
    <script src="${pageContext.request.contextPath}/js/alert.js" defer></script>
    <link href="${pageContext.request.contextPath}/css/alert.css" rel="stylesheet" />
    <title>Matterleast</title>
</head>
<body id="main-container" class="container-fluid text-left">
<div id="alertHolder"></div>

<!-- ///////////MODALS///////// -->
<!-- New Groups Modal -->
<div class="modal fade" id="newGroupModal" tabindex="-1" aria-labelledby="newGroupLabel" aria-hidden="true">
    <div class="modal-dialog">
        <div class="modal-content">
            <form id="new-group-form" method="post" action="${pageContext.request.contextPath}${Paths.INDEX}"
                    enctype="multipart/form-data">
                <div class="modal-header">
                    <h1 class="modal-title fs-5" id="newGroupLabel">Create a group</h1>
                    <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
                </div>
                <div class="modal-body">
                    <label for="groupInputName" class="form-label">Group name</label>
                    <input type="text" name="group-name" class="form-control" id="groupInputName">


                    <label for="groupImageInput" class="form-label">Miniature du groupe</label>
                    <br>
                    <input type="file" id="groupImageInput" name="group-image" class="form-control" accept="image/*" />

                    <input type="hidden" name="type" value="group" id="groupModalType" />
                    <input type="hidden" name="index" value="-1" id="groupModalIndex" />
                </div>
                <div class="modal-footer">
                    <!--					<button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Close</button>-->
                    <button type="submit" class="btn btn-primary round-box highlight-hover">Create</button>
                </div>
            </form>
        </div>
    </div>
</div>
<%
    User currentUser = (User) (request.getAttribute("user"));
    GroupChat group = (GroupChat) request.getAttribute("group");
    String groupName = (group != null) ? group.getGroupName() : "INVALID";
    int groupId = (group != null) ? group.getGid() : -1;
%>
<!-- Edit Groups Modal -->
<div class="modal fade" id="editGroupModal" tabindex="-1" aria-labelledby="editGroupLabel" aria-hidden="true">
    <div class="modal-dialog">
        <div class="modal-content">
            <form id="edit-group-form" method="post" action="${pageContext.request.contextPath}${Paths.INDEX}"
                    enctype="multipart/form-data">
                <div class="modal-header">
                    <h1 class="modal-title fs-5" id="editGroupLabel">Edit a group</h1>
                    <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
                </div>
                <div class="modal-body">
                    <label for="editGroupName" class="form-label">Group name</label>
                    <input type="text" name="group-name" class="form-control" id="editGroupName"
                            value="<%=groupName %>">


                    <label for="editGroupImage" class="form-label">Nouvelle miniature du groupe</label>
                    <br>
                    <input type="file" id="editGroupImage" name="group-image" class="form-control" accept="image/*" />

                    <input type="hidden" name="type" value="group" />
                    <input type="hidden" name="index" value="<%=groupId%>" />
                </div>
                <div class="modal-footer">
                    <!--					<button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Close</button>-->
                    <button type="submit" class="btn btn-primary round-box highlight-hover">Save</button>
                </div>
            </form>
        </div>
    </div>
</div>
<!-- Friends Modal -->
<div class="modal fade" id="addFriendModal" tabindex="-1" aria-labelledby="addFriendLabel" aria-hidden="true">
    <div class="modal-dialog">
        <div class="modal-content">
            <form id="add-friend-form" method="post" action="${pageContext.request.contextPath}${Paths.INDEX}">
                <div class="modal-header">
                    <h1 class="modal-title fs-5" id="addFriendLabel">Add a friend</h1>
                    <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
                </div>
                <div class="modal-body">
                    <label for="friendNameInput" class="form-label">Friend uid</label>
                    <input type="text" name="friend-uid" class="form-control" id="friendNameInput">
                    <input type="hidden" name="type" value="friend" />
                </div>
                <div class="modal-footer">
                    <button type="submit" class="btn btn-primary">Add</button>
                </div>
            </form>
        </div>
    </div>
</div>
<!-- Settings Modal -->
<div class="modal fade" id="settingsModal" tabindex="-1" aria-labelledby="settingsLabel" aria-hidden="true">
    <div class="modal-dialog">
        <div class="modal-content">
            <form id="settings-form" method="post" action="${pageContext.request.contextPath}${Paths.USER_SETTINGS}"
                    enctype="multipart/form-data">
                <div class="modal-header">
                    <h1 class="modal-title fs-5" id="settingsLabel">Settings</h1>
                    <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
                </div>
                <div class="modal-body">
                    <label for="uid" class="form-label">UID :</label>
                    <input id="uid" class="form-control" name="uid" value="<%=currentUser.getUid()%>" type="text" />

                    <label for="pseudo" class="form-label">Pseudo :</label>
                    <input id="pseudo" class="form-control" name="pseudo" value="<%=currentUser.getPseudo()%>"
                            type="text" />

                    <label for="email" class="form-label">Email :</label>
                    <input id="email" class="form-control" name="email" value="<%=currentUser.getEmail()%>"
                            type="text" />

                    <label for="password" class="form-label">Password :</label>
                    <input id="password" class="form-control" name="password" value="<%=currentUser.getPassword()%>"
                            type="text" />

                    <label for="userImageInput" class="form-label">Photo de profil:</label>
                    <br>
                    <input type="file" id="userImageInput" class="form-control" name="user-image" accept="image/*" />

                </div>
                <div class="modal-footer">
                    <!--					<button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Close</button>-->
                    <button type="submit" class="btn btn-primary round-box highlight-hover">Confirm</button>
                </div>
            </form>
        </div>
    </div>
</div>

<!-- Add Friend to Group Modal -->
<div class="modal fade" id="selectFriendModal" tabindex="-1" aria-labelledby="selectFriendLabel" aria-hidden="true">
    <div class="modal-dialog">
        <div class="modal-content">
            <form id="select-friend-form" method="post" action="${pageContext.request.contextPath}${Paths.MEMBERLIST}">
                <div class="modal-header">
                    <h1 class="modal-title fs-5" id="selectFriendLabel">Select a friend</h1>
                    <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
                </div>
                <div class="modal-body">
                    <select class="form-select" aria-label="Friend" name="user">
                        <option selected>Open this select menu</option>
                        <% String addableOptions = "";
                            if (groupId != -1) {
                                addableOptions = AppFrame.getAddableUsersOptions(groupId, currentUser.getUid());
                            }%><%= addableOptions%>
                    </select>
                    <input type="hidden" name="type" value="add" />
                    <input type="hidden" name="group" value="<%=groupId%>" />
                </div>
                <div class="modal-footer">
                    <!--					<button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Close</button>-->
                    <button type="submit" class="btn btn-primary round-box highlight-hover">Select</button>
                </div>
            </form>
        </div>
    </div>
</div>

<!-- Remove User from Group Modal -->
<div class="modal fade" id="removeFromGroupModal" tabindex="-1" aria-labelledby="removeFromGroupLabel"
        aria-hidden="true">
    <div class="modal-dialog">
        <div class="modal-content">
            <form id="remove-from-group-form" method="post"
                    action="${pageContext.request.contextPath}${Paths.MEMBERLIST}">
                <div class="modal-header">
                    <h1 class="modal-title fs-5" id="removeFromGroupLabel">Kick a user</h1>
                    <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
                </div>
                <div class="modal-body">
                    <select class="form-select" aria-label="Friend" name="user">
                        <option selected>Kick user</option>
                        <% String removableOptions = "";
                            if (groupId != -1) {
                                removableOptions = AppFrame.getRemovableUsersOptions(groupId);
                            }%><%= removableOptions%>
                    </select>
                    <input type="hidden" name="type" value="remove" />
                    <input type="hidden" name="group" value="<%=groupId%>" />
                </div>
                <div class="modal-footer">
                    <button type="submit" class="btn btn-primary round-box highlight-hover">Kick him!</button>
                </div>
            </form>
        </div>
    </div>
</div>

<div id="main-row" class="row">

    <div id="contacts-col" class="col-sm-3 col-lg-2 col-4 d-flex flex-column">
        <div class="dropdown-center d-flex flex-row justify-content-start align-items-center">
            <button id="user-portrait" class="btn highlight-hover" type="button" data-bs-toggle="dropdown"
                    aria-expanded="false">
                <img src="${pageContext.request.contextPath}${Paths.IMAGE}?iid=<%=currentUser.getIid()%>" alt="lui">
            </button>
            <p id="user-name"><%=currentUser.getPseudo()%></p>
            <ul class="dropdown-menu">
                <li>
                    <button type="button" class="dropdown-item"
                            href="${pageContext.request.contextPath}${Paths.USER_SETTINGS}" data-bs-toggle="modal"
                            data-bs-target="#settingsModal">
                        <img src="${pageContext.request.contextPath}/assets/icons/black/settings_24dp_000000_FILL0_wght400_GRAD0_opsz24.svg"
                                alt="settings icon">
                        Settings
                    </button>
                </li>
                <li><a class="dropdown-item" href="${pageContext.request.contextPath}${Paths.LOGOUT}">
                    <img src="${pageContext.request.contextPath}/assets/icons/black/logout_24dp_000000_FILL0_wght400_GRAD0_opsz24.svg"
                            alt="logout icon">
                    Logout</a></li>
            </ul>
        </div>
        <%boolean isFriendView = group != null && group.getIsDM();
            String hideForFriends = (isFriendView) ? "d-none" : "";
            String showForFriends = (isFriendView) ? "" : "d-none";

            boolean isAdmin = group != null && (group.getOwnerUid().equals(currentUser.getUid())) && !group.getIsDM();
            String showForAdmin = (isAdmin) ? "" : "d-none";
            String hideForAdmin = (isAdmin) ? "d-none" : "";

            String viewDefault = (isFriendView) ? "right" : "left";%>
        <button id="view-switch" class="btn round-box d-flex justify-content-around <%=viewDefault%>" type="button">
            <img src="${pageContext.request.contextPath}/assets/group_24dp_E8EAED_FILL0_wght400_GRAD0_opsz24.svg"
                    alt="group button" class="left-icon">
            <img src="${pageContext.request.contextPath}/assets/person_24dp_E8EAED_FILL0_wght400_GRAD0_opsz24.svg"
                    alt="group button" class="right-icon">
        </button>

        <div id="contacts-list" class="d-flex flex-column flex-grow-1">
            <div id="view-groups" class="<%=hideForFriends%>">
                <%=AppFrame.getGroupChatsHTML(request)%>
                <button type="button"
                        class="add-contact btn d-flex flex-direction-row justify-content-center align-items-center round-box highlight-hover"
                        data-bs-toggle="modal" data-bs-target="#newGroupModal" id="newGroupButton">
                    <img src="${pageContext.request.contextPath}/assets/group_add_24dp_E8EAED_FILL0_wght400_GRAD0_opsz24.svg"
                            alt="add contact button" width="24" height="24">
                    <p>Create</p>
                </button>
            </div>
            <div id="view-friends" class="<%=showForFriends%>">
                <%=AppFrame.getFriendsHTML(request)%>
                <button type="button"
                        class="add-contact btn d-flex flex-direction-row justify-content-center align-items-center round-box highlight-hover"
                        data-bs-toggle="modal" data-bs-target="#addFriendModal" id="addFriendButton">
                    <img src="${pageContext.request.contextPath}/assets/person_add_24dp_E8EAED_FILL0_wght400_GRAD0_opsz24.svg"
                            alt="add contact button" width="24" height="24">
                    <p>Add</p>
                </button>
            </div>
        </div>
    </div>

    <div id="messages-col" class="col-sm-9 col-lg-10 col-8 d-flex flex-column">
        <%
            User friendIfDm = (User) request.getAttribute("friend");
			String friendUid = (friendIfDm != null) ? friendIfDm.getUid(): "";
            String shownTitle = "INVALID";
            String hideWhenIdle = "";
            if (group == null) {
                hideWhenIdle = "d-none";
            }
            else {
                if (group.getIsDM()) {
                    shownTitle = friendIfDm.getPseudo();
                }
                else {
                    shownTitle = group.getGroupName();
                }

            }%>
        <div id="title-container"
                class="round-box d-flex flex-row align-items-center justify-content-between <%=hideWhenIdle%>">
            <p><%=shownTitle%>
            </p>

            <div class="dropdown">
                <button type="button" class="btn round-box highlight-hover" data-bs-toggle="dropdown"
                        aria-expanded="false">
                    <img src="${pageContext.request.contextPath}/assets/more_vert_24dp_E8EAED_FILL0_wght400_GRAD0_opsz24.svg"
                            alt="more">
                </button>
                <ul class="dropdown-menu">
                    <li class="<%=showForAdmin%>">
                        <button type="button" class="dropdown-item" data-bs-toggle="modal"
                                data-bs-target="#selectFriendModal">
                            <img src="${pageContext.request.contextPath}/assets/icons/black/person_add_24dp_000000_FILL0_wght400_GRAD0_opsz24.svg"
                                    alt="add friend icon">
                            Add friend
                        </button>
                    </li>
                    <li class="<%=showForAdmin%>">
                        <button class="dropdown-item" data-bs-toggle="modal" data-bs-target="#editGroupModal"
                                id="editGroupButton">
                            <img src="${pageContext.request.contextPath}/assets/icons/black/edit_24dp_000000_FILL0_wght400_GRAD0_opsz24.svg"
                                    alt="edit group icon">
                            Edit group
                        </button>
                    </li>
                    <li class="<%=showForAdmin%>">
                        <button type="button" class="dropdown-item" data-bs-toggle="modal"
                                data-bs-target="#removeFromGroupModal">
                            <img src="${pageContext.request.contextPath}/assets/icons/black/hardware_24dp_000000_FILL0_wght400_GRAD0_opsz24.svg"
                                    alt="Kick user icon">
                            Kick user
                        </button>
                    </li>
                    <li class="<%=hideForAdmin%> <%=hideForFriends%>">
                        <form method="post" action="${pageContext.request.contextPath}${Paths.MEMBERLIST}">
                            <input type="hidden" name="type" value="remove" />
                            <input type="hidden" name="group" value="<%=groupId%>" />
                            <input type="hidden" name="user" value="<%=currentUser.getUid()%>" />

                            <button type="submit" class="dropdown-item">
                                <img src="${pageContext.request.contextPath}/assets/icons/black/logout_24dp_000000_FILL0_wght400_GRAD0_opsz24.svg"
                                        alt="quit group icon">
                                Quit group
                            </button>
                        </form>
                    </li>
                    <li class="<%=showForFriends%>">
                        <form method="post" action="${pageContext.request.contextPath}${Paths.INDEX}">
                            <input type="hidden" name="friend-uid" value="<%=friendUid%>" />
                            <input type="hidden" name="type" value="friend" />

                            <button type="submit" class="dropdown-item">
                                <img src="${pageContext.request.contextPath}/assets/icons/black/person_remove_24dp_000000_FILL0_wght400_GRAD0_opsz24.svg" alt="unfriend icon">
                                Unfriend
                            </button>
                        </form>
                    </li>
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
                    enctype="multipart/form-data" id="message-bar-container"
                    class="d-flex flex-row align-items-center <%=hideWhenIdle%>" target="messages-iframe" autocomplete="off">
                <!--Attach file button-->
                <input type="file" id="file-input" name="file-input" style="display: none" accept="image/*"/>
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
