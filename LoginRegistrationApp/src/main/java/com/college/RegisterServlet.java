
package com.college;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String confirmPassword =
                request.getParameter("confirmPassword");

        // 1. Check for empty fields
        if (name == null || email == null ||
            password == null || confirmPassword == null ||
            name.trim().isEmpty() || email.trim().isEmpty() ||
            password.isEmpty() || confirmPassword.isEmpty()) {

            request.setAttribute("error", "All fields are required.");
            request.getRequestDispatcher("/register.jsp")
                   .forward(request, response);
            return;
        }

        name = name.trim();
        email = email.trim().toLowerCase();

        // 2. Check password length
        if (password.length() < 8) {
            request.setAttribute("error",
                    "Password must contain at least 8 characters.");
            request.getRequestDispatcher("/register.jsp")
                   .forward(request, response);
            return;
        }

        // 3. Check password confirmation
        if (!password.equals(confirmPassword)) {
            request.setAttribute("error",
                    "Passwords do not match.");
            request.getRequestDispatcher("/register.jsp")
                   .forward(request, response);
            return;
        }

        // 4. Hash password and save user
        try {
            String hashedPassword =
                    PasswordUtil.hashPassword(password);

            String sql =
                    "INSERT INTO users (name, email, password_hash) "
                    + "VALUES (?, ?, ?)";

            try (Connection con = DBConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, name);
                ps.setString(2, email);
                ps.setString(3, hashedPassword);

                ps.executeUpdate();
            }

            response.sendRedirect(
                    request.getContextPath()
                    + "/login.jsp?registered=1");

        } catch (SQLException e) {

            // MySQL error code 1062 = duplicate entry
            if (e.getErrorCode() == 1062) {
                request.setAttribute("error",
                        "This email is already registered.");
            } else {
                throw new ServletException(
                        "Unable to register user.", e);
            }

            request.getRequestDispatcher("/register.jsp")
                   .forward(request, response);

        } catch (Exception e) {
            throw new ServletException(
                    "Password processing failed.", e);
        }
    }
}
