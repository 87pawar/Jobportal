<html>
<head>
    <meta charset="UTF-8">
    <title>Job Seeker Dashboard</title>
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
                    <a href="viewJobs">View Jobs</a>
                    <a href="logout">Logout</a>
                </div>
            </div>
        </header>
        <div class="main-card">
            <h1 class="section-title">Job Seeker Dashboard</h1>
            <p>Browse available positions posted by employers.</p>

            <% String error = (String) request.getAttribute("error"); %>
            <% String success = (String) request.getAttribute("success"); %>
            <% if (error != null) { %>
                <div class="error-message"><%= error %></div>
            <% } %>
            <% if (success != null) { %>
                <div style="margin-bottom: 18px; padding: 14px 16px; border-radius: 12px; background: #d1fae5; color: #065f46; border: 1px solid #a7f3d0;"><%= success %></div>
            <% } %>

            <div class="card-actions">
                <a class="button button-primary" href="viewJobs">View Jobs</a>
            </div>

            <hr style="margin: 24px 0; border: none; border-top: 1px solid #e2e8f0;">

            <h2 style="margin-top: 0;">Upload Resume</h2>
            <form action="uploadResume" method="post" enctype="multipart/form-data">
                <div class="form-group">
                    <label for="resume">Select Resume File (PDF, DOC, DOCX)</label>
                    <input type="file" id="resume" name="resume" accept=".pdf,.doc,.docx" required>
                </div>
                <input type="submit" class="button button-secondary" value="Upload Resume">
            </form>
        </div>
        <footer>
            Job Portal
        </footer>
    </div>
</body>
</html>