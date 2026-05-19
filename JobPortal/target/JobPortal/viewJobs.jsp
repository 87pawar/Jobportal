<%@ page import="java.util.List, com.jobportal.model.Job" %>
<html>
<head>
    <meta charset="UTF-8">
    <title>View Jobs</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="page-shell">
        <header>
            <div class="nav-bar">
                <a class="nav-brand" href="index.jsp">Job Portal</a>
                <div class="nav-links">
                    <a href="index.jsp">Home</a>
                    <a href="login.jsp">Login</a>
                    <a href="register.jsp">Register</a>
                    <a href="jobseekerHome.jsp">Dashboard</a>
                </div>
            </div>
        </header>
        <div class="main-card">
            <h1 class="section-title">Available Jobs</h1>

            <%
                String error = (String) request.getAttribute("error");
                List<Job> jobs = (List<Job>) request.getAttribute("jobs");
            %>

            <% if (error != null) { %>
                <div class="error-message"><%= error %></div>
            <% } %>
            <% String success = (String) request.getAttribute("success"); %>
            <% if (success != null) { %>
                <div style="margin-bottom: 18px; padding: 14px 16px; border-radius: 12px; background: #d1fae5; color: #065f46; border: 1px solid #a7f3d0;"><%= success %></div>
            <% } %>

            <% if (jobs == null || jobs.isEmpty()) { %>
                <p>No jobs available at the moment.</p>
            <% } else { %>
                <table>
                    <tr>
                        <th>Title</th>
                        <th>Company</th>
                        <th>Location</th>
                        <th>Description</th>
                        <th>Action</th>
                    </tr>
                    <% for (Job job : jobs) { %>
                        <tr>
                            <td><%= job.getTitle() %></td>
                            <td><%= job.getCompany() %></td>
                            <td><%= job.getLocation() %></td>
                            <td><%= job.getDescription() %></td>
                            <td>
                                <form action="${pageContext.request.contextPath}/applyJob" method="post" style="display:inline;">
                                    <input type="hidden" name="jobId" value="<%= job.getId() %>">
                                    <input type="submit" class="button button-primary" value="Apply" style="padding: 8px 16px; font-size: 0.9rem;">
                                </form>
                            </td>
                        </tr>
                    <% } %>
                </table>
            <% } %>

            <div class="card-actions">
                <a class="button button-secondary" href="jobseekerHome.jsp">Back to Dashboard</a>
            </div>
        </div>
        <footer>
            Job Portal
        </footer>
    </div>
</body>
</html>
