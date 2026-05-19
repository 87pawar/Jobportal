package com.jobportal.servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.sql.SQLException; 

import com.jobportal.db.DBConnection;
import com.jobportal.model.Job;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class ViewJobsServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        List<Job> jobs = new ArrayList<>();

        try {
            Connection con = DBConnection.getConnection();
            createJobsTableIfNeeded(con);
            PreparedStatement ps = con.prepareStatement(
                "SELECT id, title, company, location, description FROM jobs ORDER BY id DESC");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Job job = new Job(
                    rs.getInt("id"),
                    rs.getString("title"),
                    rs.getString("company"),
                    rs.getString("location"),
                    rs.getString("description")
                );
                jobs.add(job);
            }

            rs.close();
            ps.close();

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Unable to load jobs: " + e.getMessage());
        }

        String success = (String) request.getSession().getAttribute("success");
        if (success != null) {
            request.setAttribute("success", success);
            request.getSession().removeAttribute("success");
        }

        String error = (String) request.getSession().getAttribute("error");
        if (error != null) {
            request.setAttribute("error", error);
            request.getSession().removeAttribute("error");
        }

        request.setAttribute("jobs", jobs);
        request.getRequestDispatcher("viewJobs.jsp").forward(request, response);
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
