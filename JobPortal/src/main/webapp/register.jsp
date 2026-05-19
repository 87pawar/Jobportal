<html>
<head>
    <meta charset="UTF-8">
    <title>Register</title>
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
            <h1 class="section-title">Register</h1>
            <form action="register" method="post">
                <div class="form-group">
                    <label for="name">Name</label>
                    <input type="text" id="name" name="name" placeholder="Name" required>
                </div>
                <div class="form-group">
                    <label for="email">Email</label>
                    <input type="email" id="email" name="email" placeholder="Email" required>
                </div>
                <div class="form-group">
                    <label for="password">Password</label>
                    <input type="password" id="password" name="password" placeholder="Password" required>
                </div>
                <div class="form-group">
                    <label for="role">Role</label>
                    <select id="role" name="role">
                        <option value="jobseeker">Job Seeker</option>
                        <option value="employer">Employer</option>
                    </select>
                </div>
                <input type="submit" class="button button-primary" value="Register">
            </form>
            <div class="card-actions">
                <a class="button-link" href="login.jsp">Already have an account?</a>
            </div>
        </div>
        <footer>
            Job Portal
        </footer>
    </div>
</body>
</html>