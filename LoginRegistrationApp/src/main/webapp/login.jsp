
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html>
<head>
    <title>User Login</title>

    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f2f4f7;
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh;
        }

        .login-box {
            background: white;
            padding: 30px;
            width: 320px;
            border-radius: 10px;
            box-shadow: 0 0 10px #ccc;
        }

        h2 {
            text-align: center;
        }

        input {
            width: 100%;
            padding: 10px;
            margin: 10px 0;
            box-sizing: border-box;
        }

        button {
            width: 100%;
            padding: 10px;
            background: #2563eb;
            color: white;
            border: none;
            cursor: pointer;
        }

        .error {
            color: red;
            text-align: center;
        }

        p {
            text-align: center;
        }
    </style>
</head>

<body>

    <div class="login-box">

        <h2>User Login</h2>

        <% if (request.getAttribute("error") != null) { %>
            <p class="error">
                <%= request.getAttribute("error") %>
            </p>
        <% } %>

        <form action="login" method="post" onsubmit="return validateLogin()">

            <input type="email" id="email" name="email"
                   placeholder="Enter Email">

            <input type="password" id="password" name="password"
                   placeholder="Enter Password">

            <p id="validationError" class="error"></p>

            <button type="submit">Login</button>

        </form>

        <p>
            New user?
            <a href="register.jsp">Register here</a>
        </p>

    </div>

    <script>
        function validateLogin() {

            var email = document.getElementById("email").value.trim();
            var password = document.getElementById("password").value;

            var error = document.getElementById("validationError");

            if (email === "" || password === "") {
                error.innerHTML = "Please fill in all fields.";
                return false;
            }

            return true;
        }
    </script>

</body>
</html>
