package com.jobportal.servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.jobportal.db.DBConnection;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class PostJobServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("postJob.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String title = request.getParameter("title");
        String company = request.getParameter("company");
        String location = request.getParameter("location");
        String description = request.getParameter("description");

        try {
            Connection con = DBConnection.getConnection();
            createJobsTableIfNeeded(con);

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO jobs(title, company, location, description) VALUES(?,?,?,?)");
            ps.setString(1, title);
            ps.setString(2, company);
            ps.setString(3, location);
            ps.setString(4, description);

            int i = ps.executeUpdate();
            ps.close();

            if (i > 0) {
                response.sendRedirect("employerHome.jsp");
            } else {
                response.getWriter().println("Failed to post job.");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Error posting job: " + e.getMessage());
        }
    }

    private void createJobsTableIfNeeded(Connection con) throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS jobs ("
                   + "id INT AUTO_INCREMENT PRIMARY KEY, "
                   + "title VARCHAR(255), "
                   + "company VARCHAR(255), "
                   + "location VARCHAR(255), "
                   + "description TEXT, "
                   + "posted_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP)";
        con.createStatement().executeUpdate(sql);

        try (PreparedStatement check = con.prepareStatement("SHOW COLUMNS FROM jobs LIKE 'posted_at'")) {
            try (ResultSet rs = check.executeQuery()) {
                if (!rs.next()) {
                    con.createStatement().executeUpdate(
                        "ALTER TABLE jobs ADD posted_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP");
                }
            }
        }
    }
}
