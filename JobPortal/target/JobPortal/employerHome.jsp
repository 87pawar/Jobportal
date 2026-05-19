<html>
<head>
    <meta charset="UTF-8">
    <title>Employer Dashboard</title>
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
                    <a href="postJob">Post Job</a>
                    <a href="logout">Logout</a>
                </div>
            </div>
        </header>
        <div class="main-card">
            <h1 class="section-title">Employer Dashboard</h1>
            <p>Use this dashboard to post new openings for job seekers.</p>
            <div class="card-actions">
                <a class="button button-primary" href="postJob">Post Job</a>
            </div>
        </div>
        <footer>
            Job Portal
        </footer>
    </div>
</body>
</html>