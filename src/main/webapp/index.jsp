
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Complaint Management System</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/purple-theme.css?v=1">
</head>

<body>

    <header>
        <h2>Complaint Management System</h2>

        <nav>
            <a href="${pageContext.request.contextPath}/index.jsp">Home</a>
            <a href="${pageContext.request.contextPath}/login.jsp">Login</a>
            <a href="${pageContext.request.contextPath}/register.jsp">Register</a>
        </nav>
    </header>

    <main class="hero">
        <h1>Welcome to Complaint Management System</h1>

        <p>
            Submit your complaints, track their status,
            and receive timely updates.
        </p>

        <a href="${pageContext.request.contextPath}/login.jsp"
           class="btn">Login</a>

        <a href="${pageContext.request.contextPath}/register.jsp"
           class="btn secondary">Register</a>
    </main>

    <footer>
        <p>&copy; 2026 Complaint Management System</p>
    </footer>

</body>
</html>
