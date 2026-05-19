<html>
<head>
    <meta charset="UTF-8">
    <title>Post Job</title>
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
                    <a href="employerHome.jsp">Dashboard</a>
                </div>
            </div>
        </header>
        <div class="main-card">
            <h1 class="section-title">Post a New Job</h1>
            <form action="postJob" method="post">
                <div class="form-group">
                    <label for="title">Job Title</label>
                    <input type="text" id="title" name="title" required>
                </div>
                <div class="form-group">
                    <label for="company">Company</label>
                    <input type="text" id="company" name="company" required>
                </div>
                <div class="form-group">
                    <label for="location">Location</label>
                    <input type="text" id="location" name="location" required>
                </div>
                <div class="form-group">
                    <label for="description">Description</label>
                    <textarea id="description" name="description" required></textarea>
                </div>
                <input type="submit" class="button button-primary" value="Post Job">
            </form>
            <div class="card-actions">
                <a class="button-link" href="employerHome.jsp">Back to Dashboard</a>
            </div>
        </div>
        <footer>
            Job Portal
        </footer>
    </div>
</body>
</html>
