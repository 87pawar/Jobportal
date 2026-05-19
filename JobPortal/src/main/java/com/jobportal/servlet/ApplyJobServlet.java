package com.jobportal.servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.jobportal.db.DBConnection;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class ApplyJobServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        // Check if user is logged in as jobseeker
        String userRole = (String) request.getSession().getAttribute("userRole");
        if (userRole == null || !userRole.equals("jobseeker")) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        Integer userId = (Integer) request.getSession().getAttribute("userId");
        if (userId == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        String jobIdStr = request.getParameter("jobId");
        if (jobIdStr == null || jobIdStr.isEmpty()) {
            request.getSession().setAttribute("error", "Invalid job ID.");
            response.sendRedirect(request.getContextPath() + "/viewJobs");
            return;
        }

        int jobId;
        try {
            jobId = Integer.parseInt(jobIdStr);
        } catch (NumberFormatException e) {
            request.getSession().setAttribute("error", "Invalid job ID.");
            response.sendRedirect(request.getContextPath() + "/viewJobs");
            return;
        }

        try {
            Connection con = DBConnection.getConnection();
            createApplicationsTableIfNeeded(con);

            // Check if already applied
            PreparedStatement checkPs = con.prepareStatement(
                "SELECT id FROM applications WHERE user_id = ? AND job_id = ?");
            checkPs.setInt(1, userId);
            checkPs.setInt(2, jobId);
            if (checkPs.executeQuery().next()) {
                checkPs.close();
                request.getSession().setAttribute("error", "You have already applied to this job.");
                response.sendRedirect(request.getContextPath() + "/viewJobs");
                return;
            }
            checkPs.close();

            // Insert application
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO applications(user_id, job_id) VALUES(?,?)");
            ps.setInt(1, userId);
            ps.setInt(2, jobId);
            ps.executeUpdate();
            ps.close();

            request.getSession().setAttribute("success", "Applied for the job successfully!");
            response.sendRedirect(request.getContextPath() + "/viewJobs");

        } catch (Exception e) {
            e.printStackTrace();
            request.getSession().setAttribute("error", "Failed to apply: " + e.getMessage());
            response.sendRedirect(request.getContextPath() + "/viewJobs");
        }
    }

    private void createApplicationsTableIfNeeded(Connection con) throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS applications ("
                   + "id INT AUTO_INCREMENT PRIMARY KEY, "
                   + "user_id INT, "
                   + "job_id INT, "
                   + "applied_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP, "
                   + "FOREIGN KEY (user_id) REFERENCES users(id), "
                   + "FOREIGN KEY (job_id) REFERENCES jobs(id))";
        con.createStatement().executeUpdate(sql);
    }
}
