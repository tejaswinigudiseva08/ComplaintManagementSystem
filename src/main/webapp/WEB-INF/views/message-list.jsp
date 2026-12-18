<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Messages</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/purple-theme.css?v=1">
</head>
<body class="bg-light">
<div class="container mt-5">
    <h3>Choose a complaint to view its messages</h3>
    <c:if test="${empty complaints}">
        <div class="alert alert-info">There are no complaints yet, so there are no messages.</div>
    </c:if>
    <div class="list-group">
        <c:forEach var="item" items="${complaints}">
            <a class="list-group-item list-group-item-action"
               href="${pageContext.request.contextPath}/messages?complaintId=${item.complaintId}">
                #${item.complaintId} - <c:out value="${item.subject}"/> (<c:out value="${item.status}"/>)
            </a>
        </c:forEach>
    </div>
    <a class="btn btn-secondary mt-3" href="${pageContext.request.contextPath}/dashboard">Back to Dashboard</a>
</div>
</body>
</html>
