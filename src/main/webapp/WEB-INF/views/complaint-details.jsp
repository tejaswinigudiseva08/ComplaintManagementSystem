
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Complaint Details</title>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
      rel="stylesheet">

<link rel="stylesheet" href="${pageContext.request.contextPath}/css/purple-theme.css?v=1">
</head>
<body class="bg-light">

<div class="container mt-5">

    <div class="card shadow">

        <div class="card-header bg-primary text-white">
            <h3>Complaint Details</h3>
        </div>

        <div class="card-body">

            <c:choose>

                <c:when test="${not empty complaint}">

                    <h5 class="mb-3">
                        <c:out value="${complaint.subject}"/>
                    </h5>

                    <table class="table table-bordered">

                        <tr>
                            <th>Complaint ID</th>
                            <td><c:out value="${complaint.complaintId}"/></td>
                        </tr>

                        <tr>
                            <th>Tracking ID</th>
                            <td><c:out value="${complaint.trackingId}"/></td>
                        </tr>

                        <tr>
                            <th>Category ID</th>
                            <td><c:out value="${complaint.categoryId}"/></td>
                        </tr>

                        <tr>
                            <th>Department ID</th>
                            <td>
                                <c:out value="${complaint.departmentId}"
                                       default="Not assigned"/>
                            </td>
                        </tr>

                        <tr>
                            <th>Status</th>
                            <td>
                                <span class="badge bg-info text-dark">
                                    <c:out value="${complaint.status}"/>
                                </span>
                            </td>
                        </tr>

                        <tr>
                            <th>Anonymous Complaint</th>
                            <td>
                                <c:choose>
                                    <c:when test="${complaint.anonymous}">
                                        Yes
                                    </c:when>
                                    <c:otherwise>
                                        No
                                    </c:otherwise>
                                </c:choose>
                            </td>
                        </tr>

                        <tr>
                            <th>Description</th>
                            <td>
                                <c:out value="${complaint.description}"/>
                            </td>
                        </tr>

                        <tr>
                            <th>Created At</th>
                            <td><c:out value="${complaint.createdAt}"/></td>
                        </tr>

                        <tr>
                            <th>Last Updated</th>
                            <td><c:out value="${complaint.updatedAt}"/></td>
                        </tr>

                        <tr>
                            <th>SLA Deadline</th>
                            <td>
                                <c:out value="${complaint.slaDeadline}"
                                       default="Not assigned"/>
                            </td>
                        </tr>

                        <tr>
                            <th>Resolved At</th>
                            <td>
                                <c:out value="${complaint.resolvedAt}"
                                       default="Not resolved"/>
                            </td>
                        </tr>

                    </table>

                    <hr>

                    <h5>Complaint Actions</h5>

                    <a href="${pageContext.request.contextPath}/complaint/history?complaintId=${complaint.complaintId}"
                       class="btn btn-primary mb-2">
                        View History
                    </a>

                    <a href="${pageContext.request.contextPath}/messages?complaintId=${complaint.complaintId}"
                       class="btn btn-info mb-2">
                        Messages
                    </a>

                    <c:if test="${complaint.status eq 'RESOLVED'}">

                        <a href="${pageContext.request.contextPath}/feedback?complaintId=${complaint.complaintId}"
                           class="btn btn-success mb-2">
                            Submit Feedback
                        </a>

                        <form action="${pageContext.request.contextPath}/complaint/reopen"
                              method="post" class="d-inline">

                            <input type="hidden"
                                   name="complaintId"
                                   value="${complaint.complaintId}">

                            <button type="submit"
                                    class="btn btn-warning mb-2">
                                Reopen Complaint
                            </button>

                        </form>

                    </c:if>

                    <br>

                    <a href="${pageContext.request.contextPath}/complaint/list"
                       class="btn btn-secondary mt-3">
                        Back to Complaints
                    </a>

                </c:when>

                <c:otherwise>

                    <div class="alert alert-danger">
                        Complaint details are not available.
                    </div>

                    <a href="${pageContext.request.contextPath}/complaint/list"
                       class="btn btn-secondary">
                        Back to Complaints
                    </a>

                </c:otherwise>

            </c:choose>

        </div>
    </div>
</div>

</body>
</html>
