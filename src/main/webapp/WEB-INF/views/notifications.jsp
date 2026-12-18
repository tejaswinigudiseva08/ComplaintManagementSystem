
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Notifications</title>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
      rel="stylesheet">

<link rel="stylesheet" href="${pageContext.request.contextPath}/css/purple-theme.css?v=1">
</head>

<body class="bg-light">

<div class="container mt-5">

    <div class="card shadow">

        <div class="card-header bg-primary text-white">
            <h3>My Notifications</h3>
        </div>

        <div class="card-body">

            <p>
                Unread Notifications:
                <span class="badge bg-danger">
                    <c:out value="${unreadCount}" default="0"/>
                </span>
            </p>

            <c:choose>

                <c:when test="${not empty notifications}">

                    <div class="table-responsive">

                        <table class="table table-bordered table-striped">

                            <thead class="table-dark">
                                <tr>
                                    <th>Notification ID</th>
                                    <th>Title</th>
                                    <th>Message</th>
                                    <th>Complaint ID</th>
                                    <th>Status</th>
                                    <th>Date</th>
                                    <th>Action</th>
                                </tr>
                            </thead>

                            <tbody>

                                <c:forEach var="notification"
                                           items="${notifications}">

                                    <tr>

                                        <td>
                                            <c:out value="${notification.notificationId}"/>
                                        </td>

                                        <td>
                                            <c:out value="${notification.title}"/>
                                        </td>

                                        <td>
                                            <c:out value="${notification.message}"/>
                                        </td>

                                        <td>
                                            <c:out value="${notification.complaintId}"
                                                   default="N/A"/>
                                        </td>

                                        <td>

                                            <c:choose>

                                                <c:when test="${notification.read}">
                                                    <span class="badge bg-success">
                                                        Read
                                                    </span>
                                                </c:when>

                                                <c:otherwise>
                                                    <span class="badge bg-danger">
                                                        Unread
                                                    </span>
                                                </c:otherwise>

                                            </c:choose>

                                        </td>

                                        <td>
                                            <c:out value="${notification.createdAt}"/>
                                        </td>

                                        <td>

                                            <c:if test="${not notification.read}">

                                                <form action="${pageContext.request.contextPath}/notification/mark-read"
                                                      method="post">

                                                    <input type="hidden"
                                                           name="notificationId"
                                                           value="${notification.notificationId}">

                                                    <button type="submit"
                                                            class="btn btn-sm btn-primary">
                                                        Mark as Read
                                                    </button>

                                                </form>

                                            </c:if>

                                        </td>

                                    </tr>

                                </c:forEach>

                            </tbody>

                        </table>

                    </div>

                </c:when>

                <c:otherwise>

                    <div class="alert alert-info">
                        You don't have any notifications yet.
                    </div>

                </c:otherwise>

            </c:choose>

            <a href="${pageContext.request.contextPath}/dashboard"
               class="btn btn-secondary mt-3">
                Back to Dashboard
            </a>

        </div>

    </div>

</div>

</body>
</html>
