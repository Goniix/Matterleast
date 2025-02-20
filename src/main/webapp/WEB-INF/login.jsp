<%@ page import="utils.Paths" %>
<!DOCTYPE html>
<html>
<head>
    <%--////////////////////COPYPASTE BLOCK///////////////////////--%>
    <link href="https://fonts.googleapis.com/css2?family=Roboto:wght@400;500;700&display=swap" rel="stylesheet">
    <script type="importmap">
        {
            "imports": {
                "@material/web/": "https://esm.run/@material/web/"
            }
        }
    </script>
    <script type="module">
        import '@material/web/all.js';
        import {styles as typescaleStyles} from '@material/web/typography/md-typescale-styles.js';

        document.adoptedStyleSheets.push(typescaleStyles.styleSheet);
    </script>
    <link href="${pageContext.request.contextPath}/css/default-style.css" rel="stylesheet" type="text/css">
    <style>
        .login-form {
            display: flex;
            flex-direction: column;
        }

        .login-form > * {
            margin-bottom: 10px;
        }
    </style>
    <%--///////////////////////////////////////////--%>

    <title>Login</title>
</head>
<body>

<h1 class="md-typescale-display-medium">MatterLeast</h1>
<form action="${pageContext.request.contextPath}${Paths.AUTH}" method="post" class="login-form">


    <md-outlined-text-field label="Username" id="uid" name="uid" type="text">
    </md-outlined-text-field>

    <md-outlined-text-field label="Password" id="password" name="password" type="password">
    </md-outlined-text-field>

    <md-filled-button>Login</md-filled-button>
    <%--    <input type="submit" value="Login">--%>
</form>
<form action="${pageContext.request.contextPath}${Paths.SIGNUP}">
    <md-filled-tonal-button>New user?</md-filled-tonal-button>
</form>


</body>
</html>