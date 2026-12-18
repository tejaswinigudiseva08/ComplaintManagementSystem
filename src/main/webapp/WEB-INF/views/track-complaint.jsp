
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Track Complaint</title>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
      rel="stylesheet">

<link rel="stylesheet" href="${pageContext.request.contextPath}/css/purple-theme.css?v=1">
</head>

<body class="bg-light">

<div class="container mt-5">

    <div class="row justify-content-center">

        <div class="col-md-7">

            <div class="card shadow">

                <div class="card-header bg-primary text-white">
                    <h3>Track Your Complaint</h3>
                </div>

                <div class="card-body">

                    <p class="text-muted">
                        Enter your complaint tracking ID to check its current status.
                    </p>

                    <c:if test="${not empty error}">
                        <div class="alert alert-danger">
                            <c:out value="${error}"/>
                        </div>
                    </c:if>

                    <c:if test="${not empty success}">
                        <div class="alert alert-success">
                            <c:out value="${success}"/>
                        </div>
                    </c:if>

                    <form action="${pageContext.request.contextPath}/complaint/track"
                          method="post">

                        <div class="mb-3">

                            <label class="form-label">
                                Tracking ID or Complaint ID
                            </label>

                            <input type="text"
                                   name="trackingId"
                                   class="form-control"
                                   placeholder="Example: CMS-AB12CD34 or 5"
                                   value="${fn:escapeXml(param.trackingId)}"
                                   required>

                        </div>

                        <button type="submit" class="btn btn-primary">
                            Track Complaint
                        </button>

                        <a href="${pageContext.request.contextPath}/dashboard"
                           class="btn btn-secondary">
                            Back to Dashboard
                        </a>

                    </form>

                </div>

                <c:if test="${not empty complaint}">
                <div class="card-footer bg-white">

                    <h5 class="mt-2 mb-3">Complaint Details</h5>

                    <table class="table table-bordered mb-3">
                        <tr><th style="width:35%">Complaint ID</th>
                            <td><c:out value="${complaint.complaintId}"/></td></tr>
                        <tr><th>Tracking ID</th>
                            <td><c:out value="${complaint.trackingId}"/></td></tr>
                        <tr><th>Subject</th>
                            <td><c:out value="${complaint.subject}"/></td></tr>
                        <tr><th>Description</th>
                            <td><c:out value="${complaint.description}"/></td></tr>
                        <tr><th>Status</th>
                            <td><span class="badge bg-primary">
                                <c:out value="${complaint.status}"/></span></td></tr>
                        <tr><th>Submitted On</th>
                            <td><c:out value="${complaint.createdAt}"/></td></tr>
                        <tr><th>Last Updated</th>
                            <td><c:out value="${complaint.updatedAt}"/></td></tr>
                        <c:if test="${not empty complaint.slaDeadline}">
                        <tr><th>SLA Deadline</th>
                            <td><c:out value="${complaint.slaDeadline}"/></td></tr>
                        </c:if>
                        <c:if test="${not empty complaint.resolvedAt}">
                        <tr><th>Resolved On</th>
                            <td><c:out value="${complaint.resolvedAt}"/></td></tr>
                        </c:if>
                    </table>

                    <a class="btn btn-outline-primary btn-sm"
                       href="${pageContext.request.contextPath}/complaint/details?complaintId=${complaint.complaintId}">
                        View Full Details
                    </a>
                </div>
                </c:if>

            </div>

        </div>

    </div>

</div>

</body>
</html>
