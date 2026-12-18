
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="com.cms.model.User" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<%
    User user = (User) session.getAttribute("loggedInUser");

    if (user == null) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>User Dashboard - CMS</title>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
      rel="stylesheet">

<link rel="stylesheet" href="${pageContext.request.contextPath}/css/purple-theme.css?v=1">
</head>

<body class="d-flex flex-column min-vh-100">

<nav class="navbar navbar-expand-lg navbar-dark bg-primary">
    <div class="container">
        <a class="navbar-brand" href="#">Complaint Management System</a>

        <div class="ms-auto">
            <a href="<%= request.getContextPath() %>/profile"
               class="btn btn-light btn-sm">Profile</a>

            <a href="<%= request.getContextPath() %>/notifications"
               class="btn btn-light btn-sm">Notifications</a>

            <a href="<%= request.getContextPath() %>/logout"
               class="btn btn-danger btn-sm">Logout</a>
        </div>
    </div>
</nav>

<div class="container mt-5">

    <div class="text-center mb-4">
        <h2>Welcome, <c:out value="${sessionScope.loggedInUser.fullName}"/>!</h2>
        <p class="text-muted">
            Welcome to your Complaint Management Dashboard.
        </p>
    </div>

    <div class="row g-4">

        <div class="col-md-4">
            <div class="card shadow-sm h-100">
                <div class="card-body text-center">
                    <h5>Submit Complaint</h5>
                    <p>Register a new complaint.</p>
                    <a href="<%= request.getContextPath() %>/categories"
                       class="btn btn-primary">Submit Now</a>
                </div>
            </div>
        </div>

        <div class="col-md-4">
            <div class="card shadow-sm h-100">
                <div class="card-body text-center">
                    <h5>My Complaints</h5>
                    <p>View your submitted complaints.</p>
                    <a href="<%= request.getContextPath() %>/complaint/list"
                       class="btn btn-primary">View Complaints</a>
                </div>
            </div>
        </div>

        <div class="col-md-4">
            <div class="card shadow-sm h-100">
                <div class="card-body text-center">
                    <h5>Track Complaint</h5>
                    <p>Check complaint status.</p>
                    <a href="<%= request.getContextPath() %>/complaint/track"
                       class="btn btn-primary">Track Now</a>
                </div>
            </div>
        </div>

        <div class="col-md-4">
            <div class="card shadow-sm h-100">
                <div class="card-body text-center">
                    <h5>Notifications</h5>
                    <p>View your latest notifications.</p>
                    <a href="<%= request.getContextPath() %>/notifications"
                       class="btn btn-primary">View Notifications</a>
                </div>
            </div>
        </div>

        <div class="col-md-4">
            <div class="card shadow-sm h-100">
                <div class="card-body text-center">
                    <h5>Messages</h5>
                    <p>Communicate with the complaint team.</p>
                    <a href="<%= request.getContextPath() %>/messages"
                       class="btn btn-primary">Open Messages</a>
                </div>
            </div>
        </div>

        <div class="col-md-4">
            <div class="card shadow-sm h-100">
                <div class="card-body text-center">
                    <h5>My Profile</h5>
                    <p>View your account information.</p>
                    <a href="<%= request.getContextPath() %>/profile"
                       class="btn btn-primary">View Profile</a>
                </div>
            </div>
        </div>

    </div>
</div>

<footer class="text-center text-white mt-auto py-3" style="background-color:#173b67;">
    <p>&copy; 2026 Complaint Management System</p>
</footer>

</body>
</html>
