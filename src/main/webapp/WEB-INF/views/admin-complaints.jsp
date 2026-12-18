<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>All Complaints</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/purple-theme.css?v=1">
</head>
<body class="bg-light">
<div class="container mt-5">
    <h2>All Complaints</h2>
    <c:if test="${not empty sessionScope.adminSuccess}">
        <div class="alert alert-success"><c:out value="${sessionScope.adminSuccess}"/></div>
        <c:remove var="adminSuccess" scope="session"/>
    </c:if>
    <c:if test="${not empty sessionScope.adminError}">
        <div class="alert alert-danger"><c:out value="${sessionScope.adminError}"/></div>
        <c:remove var="adminError" scope="session"/>
    </c:if>
    <table class="table table-bordered bg-white">
        <tr><th>ID</th><th>Subject</th><th>Description</th><th>Status</th><th>Update</th><th>Assign Staff</th><th>Chat</th><th>Delete</th></tr>
        <c:forEach var="item" items="${complaints}">
            <tr>
                <td><c:out value="${item.complaintId}"/></td>
                <td><c:out value="${item.subject}"/></td>
                <td><c:out value="${item.description}"/></td>
                <td><c:out value="${item.status}"/></td>
                <td>
                    <form class="d-flex gap-2" method="post"
                          action="${pageContext.request.contextPath}/admin/complaint/update-status">
                        <input type="hidden" name="complaintId" value="${item.complaintId}">
                        <input type="hidden" name="csrfToken" value="${sessionScope.CMS_CSRF_TOKEN}">
                        <select name="status" class="form-select">
                            <c:forTokens var="s" items="SUBMITTED,IN_PROGRESS,RESOLVED,REOPENED" delims=",">
                                <option value="${s}" ${s == item.status ? 'selected' : ''}>${s}</option>
                            </c:forTokens>
                        </select>
                        <button class="btn btn-primary btn-sm">Save</button>
                    </form>
                </td>
                <td>
                    <form class="d-flex gap-2" method="post" action="${pageContext.request.contextPath}/admin/complaint/assign">
                        <input type="hidden" name="complaintId" value="${item.complaintId}">
                        <input type="hidden" name="csrfToken" value="${sessionScope.CMS_CSRF_TOKEN}">
                        <select name="staffId" class="form-select" required>
                            <option value="">Select staff</option>
                            <c:forEach var="staff" items="${staffMembers}">
                                <option value="${staff.userId}"><c:out value="${staff.fullName}"/> (<c:out value="${staff.email}"/>)</option>
                            </c:forEach>
                        </select>
                        <button class="btn btn-outline-primary btn-sm" type="submit">Assign</button>
                    </form>
                </td>
                <td><a href="${pageContext.request.contextPath}/messages?complaintId=${item.complaintId}">Messages</a></td>
                <td>
                    <c:choose>
                        <c:when test="${item.status == 'RESOLVED'}">
                            <form method="post" action="${pageContext.request.contextPath}/admin/complaint/delete"
                                  onsubmit="return confirm('Delete this resolved complaint permanently? Its messages, feedback and assignment will also be deleted.');">
                                <input type="hidden" name="complaintId" value="${item.complaintId}">
                                <input type="hidden" name="csrfToken" value="${sessionScope.CMS_CSRF_TOKEN}">
                                <button class="btn btn-danger btn-sm" type="submit">Delete</button>
                            </form>
                        </c:when>
                        <c:otherwise>
                            <button class="btn btn-secondary btn-sm" type="button" disabled>Only resolved</button>
                        </c:otherwise>
                    </c:choose>
                </td>
            </tr>
        </c:forEach>
    </table>
    <a class="btn btn-secondary" href="${pageContext.request.contextPath}/admin/dashboard">Back</a>
</div>
</body>
</html>
