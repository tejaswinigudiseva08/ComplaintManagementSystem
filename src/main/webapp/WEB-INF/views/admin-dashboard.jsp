<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Admin Dashboard</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/purple-theme.css?v=1">
</head>
<body class="bg-light">
<div class="container mt-5">
    <h2>Admin Dashboard</h2>
    <p>Welcome, <c:out value="${sessionScope.loggedInUser.fullName}"/></p>
    <a class="btn btn-primary" href="${pageContext.request.contextPath}/admin/complaints">Manage Complaints</a>
    <a class="btn btn-info" href="${pageContext.request.contextPath}/analytics">Analytics</a>
    <a class="btn btn-secondary" href="${pageContext.request.contextPath}/messages">Messages</a>
    <a class="btn btn-secondary" href="${pageContext.request.contextPath}/notifications">Notifications</a>
    <a class="btn btn-danger" href="${pageContext.request.contextPath}/logout">Logout</a>
</div>
</body>
</html>
