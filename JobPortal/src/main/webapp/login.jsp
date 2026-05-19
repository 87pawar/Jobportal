<html>
<head>
    <meta charset="UTF-8">
    <title>Login</title>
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
        </header>
        <div class="main-card">
            <h1 class="section-title">Login</h1>
            <form action="login" method="post">
                <div class="form-group">
                    <label for="email">Email</label>
                    <input type="email" id="email" name="email" placeholder="Email" required>
                </div>
                <div class="form-group">
                    <label for="password">Password</label>
                    <input type="password" id="password" name="password" placeholder="Password" required>
                </div>
                <input type="submit" class="button button-primary" value="Login">
            </form>
            <div class="card-actions">
                <a class="button-link" href="register.jsp">Create an account</a>
            </div>
        </div>
        <footer>
            Job Portal
        </footer>
    </div>
</body>
</html>