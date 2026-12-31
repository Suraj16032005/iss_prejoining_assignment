
package com.college;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        // 1. Validate input
        if (email == null || password == null ||
            email.trim().isEmpty() || password.isEmpty()) {

            request.setAttribute("error",
                    "Please enter email and password.");

            request.getRequestDispatcher("/login.jsp")
                   .forward(request, response);
            return;
        }

        email = email.trim().toLowerCase();

        // 2. Search for the user in MySQL
        String sql =
                "SELECT user_id, name, password_hash "
                + "FROM users WHERE email = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    String storedHash = rs.getString("password_hash");

                    // 3. Verify password
                    if (PasswordUtil.verifyPassword(
                            password, storedHash)) {

                        // 4. Create a new session
                        HttpSession session = request.getSession();
                        request.changeSessionId();

                        session.setAttribute(
                                "userId", rs.getInt("user_id"));

                        session.setAttribute(
                                "userName", rs.getString("name"));

                        session.setMaxInactiveInterval(30 * 60);

                        // 5. Redirect to welcome page
                        response.sendRedirect(
                                request.getContextPath()
                                + "/welcome.jsp");

                        return;
                    }
                }
            }

            // Invalid email or password
            request.setAttribute("error",
                    "Invalid email or password.");

            request.getRequestDispatcher("/login.jsp")
                   .forward(request, response);

        } catch (Exception e) {
            throw new ServletException(
                    "Login failed due to a server error.", e);
        }
    }
}
