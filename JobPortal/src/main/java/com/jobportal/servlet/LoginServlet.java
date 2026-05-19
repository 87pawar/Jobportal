package com.jobportal.servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.jobportal.db.DBConnection;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                "select * from users where email=? and password=?");

            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                String role = rs.getString("role");
                int userId = rs.getInt("id");
                String name = rs.getString("name");

                // Store user info in session for role-based access
                request.getSession().setAttribute("userId", userId);
                request.getSession().setAttribute("userName", name);
                request.getSession().setAttribute("userRole", role);

                if (role.equals("employer")) {

                    response.sendRedirect("employerHome.jsp");

                } else {

                    response.sendRedirect("jobseekerHome.jsp");
                }

            } else {

                response.getWriter().println("Invalid Credentials");
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}