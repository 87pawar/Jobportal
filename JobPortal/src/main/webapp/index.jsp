<html>
<head>
    <meta charset="UTF-8">
    <title>Job Portal</title>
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
                </div>
            </div>
            <h1>Job Portal</h1>
            <p>Welcome to your job portal. Login or register to continue.</p>
        </header>

        <div class="main-card home-panel">
            <p class="section-title">Get started</p>
            <div class="button-group">
                <a class="button-link button-primary" href="login.jsp">Login</a>
                <a class="button-link button-secondary" href="register.jsp">Register</a>
            </div>
        </div>

        <footer>
            Job Portal &bull; Simple job posting and browsing
        </footer>
    </div>
</body>
</html>
