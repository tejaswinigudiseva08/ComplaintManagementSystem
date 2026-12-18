
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Admin Analytics</title>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
      rel="stylesheet">

<link rel="stylesheet" href="${pageContext.request.contextPath}/css/purple-theme.css?v=1">
</head>

<body class="bg-light">

<div class="container mt-5">

    <div class="card shadow">

        <div class="card-header bg-primary text-white">
            <h3>Complaint Analytics Dashboard</h3>
        </div>

        <div class="card-body">

            <p class="text-muted">
                Overview of complaint management system performance.
            </p>

            <div class="row g-3">

                <div class="col-md-6 col-lg-3">

                    <div class="card bg-primary text-white text-center p-3">
                        <h5>Total Complaints</h5>
                        <h2>
                            <c:out value="${totalComplaints}" default="0"/>
                        </h2>
                    </div>

                </div>

                <div class="col-md-6 col-lg-3">

                    <div class="card bg-success text-white text-center p-3">
                        <h5>Resolved</h5>
                        <h2>
                            <c:out value="${resolvedComplaints}" default="0"/>
                        </h2>
                    </div>

                </div>

                <div class="col-md-6 col-lg-3">

                    <div class="card bg-warning text-dark text-center p-3">
                        <h5>Pending</h5>
                        <h2>
                            <c:out value="${pendingComplaints}" default="0"/>
                        </h2>
                    </div>

                </div>

                <div class="col-md-6 col-lg-3">

                    <div class="card bg-info text-dark text-center p-3">
                        <h5>In Progress</h5>
                        <h2>
                            <c:out value="${inProgressComplaints}" default="0"/>
                        </h2>
                    </div>

                </div>

            </div>

            <hr class="my-4">

            <h5>Complaint Summary</h5>

            <table class="table table-bordered">

                <thead class="table-dark">
                    <tr>
                        <th>Complaint Status</th>
                        <th>Total Count</th>
                    </tr>
                </thead>

                <tbody>

                    <tr>
                        <td>Resolved</td>
                        <td>
                            <c:out value="${resolvedComplaints}" default="0"/>
                        </td>
                    </tr>

                    <tr>
                        <td>Pending</td>
                        <td>
                            <c:out value="${pendingComplaints}" default="0"/>
                        </td>
                    </tr>

                    <tr>
                        <td>In Progress</td>
                        <td>
                            <c:out value="${inProgressComplaints}" default="0"/>
                        </td>
                    </tr>

                </tbody>

            </table>

            <a href="${pageContext.request.contextPath}/admin/dashboard"
               class="btn btn-secondary mt-3">
                Back to Admin Dashboard
            </a>

        </div>

    </div>

</div>

</body>
</html>
