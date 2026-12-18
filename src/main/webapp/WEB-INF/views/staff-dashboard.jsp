<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Staff Dashboard - Complaint Management System</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/purple-theme.css?v=1">
</head>
<body class="bg-light">
<nav class="navbar navbar-dark bg-primary">
  <div class="container">
    <span class="navbar-brand">Staff Dashboard</span>
    <div class="text-white">Welcome, <c:out value="${sessionScope.loggedInUser.fullName}"/> |
      <a class="btn btn-sm btn-light" href="${pageContext.request.contextPath}/logout">Logout</a>
    </div>
  </div>
</nav>
<div class="container py-4">
  <h3>My Assigned Complaints</h3>
  <p class="text-muted">You can work only on complaints assigned to your staff account.</p>
  <c:if test="${empty assignedComplaints}">
    <div class="alert alert-info">No complaints have been assigned to you yet.</div>
  </c:if>
  <div class="table-responsive">
  <table class="table table-bordered table-striped bg-white align-middle">
    <thead><tr><th>ID</th><th>Subject</th><th>Description</th><th>Current Status</th><th>Update Status</th></tr></thead>
    <tbody>
    <c:forEach var="item" items="${assignedComplaints}">
      <tr>
        <td><c:out value="${item.complaintId}"/></td>
        <td><c:out value="${item.subject}"/></td>
        <td><c:out value="${item.description}"/></td>
        <td><span class="badge bg-secondary"><c:out value="${item.status}"/></span></td>
        <td>
          <form method="post" action="${pageContext.request.contextPath}/staff/complaint/update-status" class="d-flex gap-2">
            <input type="hidden" name="complaintId" value="${item.complaintId}">
            <input type="hidden" name="csrfToken" value="${csrfToken}">
            <select name="status" class="form-select form-select-sm" required>
              <option value="IN_PROGRESS">In Progress</option>
              <option value="RESOLVED">Resolved</option>
            </select>
            <button class="btn btn-primary btn-sm" type="submit">Update</button>
          </form>
        </td>
      </tr>
    </c:forEach>
    </tbody>
  </table>
  </div>
  <a class="btn btn-outline-secondary" href="${pageContext.request.contextPath}/messages">Messages</a>
  <a class="btn btn-outline-secondary" href="${pageContext.request.contextPath}/notifications">Notifications</a>
</div>
</body>
</html>
