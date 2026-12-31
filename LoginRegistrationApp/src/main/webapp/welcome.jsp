
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%
    // Check whether the user is logged in
    String userName = (String) session.getAttribute("userName");

    if (userName == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
    <title>Welcome</title>

    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f2f4f7;
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh;
            margin: 0;
        }

        .welcome-box {
            background: white;
            padding: 40px;
            width: 350px;
            border-radius: 10px;
            box-shadow: 0 0 10px #ccc;
            text-align: center;
        }

        h1 {
            color: #2563eb;
        }

        button {
            padding: 12px 25px;
            background: #dc2626;
            color: white;
            border: none;
            border-radius: 5px;
            cursor: pointer;
        }

        button:hover {
            background: #b91c1c;
        }
    </style>
</head>

<body>

    <div class="welcome-box">

        <h1>Welcome!</h1>

        <h2>Hello, <%= userName %>!</h2>

        <p>You have successfully logged in.</p>

        <form action="logout" method="post">
            <button type="submit">Logout</button>
        </form>

    </div>

</body>
</html>
