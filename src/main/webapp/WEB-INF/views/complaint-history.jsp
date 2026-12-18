
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Complaint History</title>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
      rel="stylesheet">

<link rel="stylesheet" href="${pageContext.request.contextPath}/css/purple-theme.css?v=1">
</head>
<body class="bg-light">

<div class="container mt-5">

    <div class="card shadow">

        <div class="card-header bg-primary text-white">
            <h3>Complaint History</h3>
        </div>

        <div class="card-body">

            <c:choose>

                <c:when test="${not empty history}">

                    <p class="text-muted">
                        Below is the history of status changes and updates
                        made to this complaint.
                    </p>

                    <div class="table-responsive">

                        <table class="table table-bordered table-striped">

                            <thead class="table-dark">
                                <tr>
                                    <th>History ID</th>
                                    <th>Old Status</th>
                                    <th>New Status</th>
                                    <th>Remarks</th>
                                    <th>Changed By</th>
                                    <th>Changed At</th>
                                </tr>
                            </thead>

                            <tbody>

                                <c:forEach var="item" items="${history}">

                                    <tr>

                                        <td>
                                            <c:out value="${item.historyId}"/>
                                        </td>

                                        <td>
                                            <c:out value="${item.oldStatus}"
                                                   default="N/A"/>
                                        </td>

                                        <td>
                                            <span class="badge bg-info text-dark">
                                                <c:out value="${item.newStatus}"/>
                                            </span>
                                        </td>

                                        <td>
                                            <c:out value="${item.remarks}"
                                                   default="No remarks"/>
                                        </td>

                                        <td>
                                            <c:out value="${item.changedBy}"/>
                                        </td>

                                        <td>
                                            <c:out value="${item.changedAt}"/>
                                        </td>

                                    </tr>

                                </c:forEach>

                            </tbody>

                        </table>

                    </div>

                </c:when>

                <c:otherwise>

                    <div class="alert alert-info">
                        No history records are available for this complaint yet.
                    </div>

                </c:otherwise>

            </c:choose>

            <a href="${pageContext.request.contextPath}/complaint/list"
               class="btn btn-secondary mt-3">
                Back to Complaints
            </a>

        </div>

    </div>

</div>

</body>
</html>
