package com.jobportal.servlet;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.jobportal.db.DBConnection;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;

@MultipartConfig(
    fileSizeThreshold = 1024 * 1024, // 1 MB
    maxFileSize = 1024 * 1024 * 10,  // 10 MB
    maxRequestSize = 1024 * 1024 * 15 // 15 MB
)
public class ResumeUploadServlet extends HttpServlet {

    private static final String UPLOAD_DIR = "uploads";

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        // Check if user is logged in as jobseeker
        String userRole = (String) request.getSession().getAttribute("userRole");
        if (userRole == null || !userRole.equals("jobseeker")) {
            response.sendRedirect("login.jsp");
            return;
        }

        Integer userId = (Integer) request.getSession().getAttribute("userId");
        if (userId == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        Part filePart = request.getPart("resume");
        if (filePart == null || filePart.getSize() == 0) {
            request.setAttribute("error", "Please select a file to upload.");
            request.getRequestDispatcher("jobseekerHome.jsp").forward(request, response);
            return;
        }

        String fileName = filePart.getSubmittedFileName();
        if (fileName == null || fileName.isEmpty()) {
            request.setAttribute("error", "Invalid file name.");
            request.getRequestDispatcher("jobseekerHome.jsp").forward(request, response);
            return;
        }

        // Validate file type (PDF, DOC, DOCX)
        String contentType = filePart.getContentType();
        if (!contentType.equals("application/pdf") &&
            !contentType.equals("application/msword") &&
            !contentType.equals("application/vnd.openxmlformats-officedocument.wordprocessingml.document")) {
            request.setAttribute("error", "Only PDF, DOC, and DOCX files are allowed.");
            request.getRequestDispatcher("jobseekerHome.jsp").forward(request, response);
            return;
        }

        try {
            // Create uploads directory if it doesn't exist
            Path uploadPath = Paths.get(getServletContext().getRealPath(""), UPLOAD_DIR);
            Files.createDirectories(uploadPath);

            // Save file
            String uniqueFileName = userId + "_" + System.currentTimeMillis() + "_" + fileName;
            Path filePath = uploadPath.resolve(uniqueFileName);
            filePart.write(filePath.toString());

            // Save file path in database
            Connection con = DBConnection.getConnection();
            createResumesTableIfNeeded(con);

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO resumes(user_id, file_name, file_path) VALUES(?,?,?) " +
                "ON DUPLICATE KEY UPDATE file_name=?, file_path=?");
            ps.setInt(1, userId);
            ps.setString(2, fileName);
            ps.setString(3, UPLOAD_DIR + "/" + uniqueFileName);
            ps.setString(4, fileName);
            ps.setString(5, UPLOAD_DIR + "/" + uniqueFileName);
            ps.executeUpdate();
            ps.close();

            request.setAttribute("success", "Resume uploaded successfully!");
            request.getRequestDispatcher("jobseekerHome.jsp").forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Failed to upload resume: " + e.getMessage());
            request.getRequestDispatcher("jobseekerHome.jsp").forward(request, response);
        }
    }

    private void createResumesTableIfNeeded(Connection con) throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS resumes ("
                   + "user_id INT PRIMARY KEY, "
                   + "file_name VARCHAR(255), "
                   + "file_path VARCHAR(500), "
                   + "uploaded_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP, "
                   + "FOREIGN KEY (user_id) REFERENCES users(id))";
        con.createStatement().executeUpdate(sql);
    }
}