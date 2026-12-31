
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html>
<head>
    <title>User Registration</title>

    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f2f4f7;
            display: flex;
            justify-content: center;
            align-items: center;
            min-height: 100vh;
            margin: 0;
        }

        .register-box {
            background: white;
            padding: 30px;
            width: 350px;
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

    <div class="register-box">

        <h2>Create Account</h2>

        <% if (request.getAttribute("error") != null) { %>
            <p class="error">
                <%= request.getAttribute("error") %>
            </p>
        <% } %>

        <form action="register" method="post"
              onsubmit="return validateRegistration()">

            <input type="text" id="name" name="name"
                   placeholder="Enter Full Name">

            <input type="email" id="email" name="email"
                   placeholder="Enter Email">

            <input type="password" id="password" name="password"
                   placeholder="Create Password">

            <input type="password" id="confirmPassword"
                   name="confirmPassword"
                   placeholder="Confirm Password">

            <p id="validationError" class="error"></p>

            <button type="submit">Register</button>

        </form>

        <p>
            Already have an account?
            <a href="login.jsp">Login here</a>
        </p>

    </div>

    <script>

        function validateRegistration() {

            var name = document.getElementById("name").value.trim();
            var email = document.getElementById("email").value.trim();
            var password = document.getElementById("password").value;
            var confirmPassword =
                document.getElementById("confirmPassword").value;

            var error = document.getElementById("validationError");

            error.innerHTML = "";

            if (name === "" || email === "" ||
                password === "" || confirmPassword === "") {

                error.innerHTML = "Please fill in all fields.";
                return false;
            }

            if (password.length < 8) {

                error.innerHTML = "Password must contain at least 8 characters.";
                return false;
            }

            if (password !== confirmPassword) {

                error.innerHTML = "Passwords do not match.";
                return false;
            }

            return true;
        }

    </script>

</body>
</html>
