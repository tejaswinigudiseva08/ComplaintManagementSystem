
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Login - Complaint Management System</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/purple-theme.css?v=1">
</head>
<body>

    <div class="form-container">

        <h2>Login</h2>

        <c:if test="${not empty error}">
            <p style="color:#b00020; margin-bottom:15px; text-align:center;">
                <c:out value="${error}"/>
            </p>
        </c:if>
        <c:if test="${not empty success}">
            <p style="color:#1e7e34; margin-bottom:15px; text-align:center;">
                <c:out value="${success}"/>
            </p>
        </c:if>

        <form action="${pageContext.request.contextPath}/login" method="post">

            <label>Email</label>
            <input type="email" name="email"
                   placeholder="Enter your email" required>

            <label>Password</label>
            <input type="password" name="password"
                   placeholder="Enter your password" required>

            <button type="submit">Login</button>

        </form>

        <p>
            Don't have an account?
            <a href="register.jsp">Register here</a>
        </p>

        <a href="index.jsp">Back to Home</a>

    </div>

</body>
</html>
