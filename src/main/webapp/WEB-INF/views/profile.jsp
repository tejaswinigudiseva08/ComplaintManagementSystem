
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>My Profile</title>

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
                    <h3>My Profile</h3>
                </div>

                <div class="card-body">

                    <c:choose>

                        <c:when test="${not empty user}">

                            <table class="table table-bordered">

                                <tr>
                                    <th>User ID</th>
                                    <td>
                                        <c:out value="${user.userId}"/>
                                    </td>
                                </tr>

                                <tr>
                                    <th>Full Name</th>
                                    <td>
                                        <c:out value="${user.fullName}"/>
                                    </td>
                                </tr>

                                <tr>
                                    <th>Email</th>
                                    <td>
                                        <c:out value="${user.email}"/>
                                    </td>
                                </tr>

                                <tr>
                                    <th>Phone</th>
                                    <td>
                                        <c:out value="${user.phone}"
                                               default="Not provided"/>
                                    </td>
                                </tr>

                                <tr>
                                    <th>Role</th>
                                    <td>
                                        <span class="badge bg-info text-dark">
                                            <c:out value="${user.role}"/>
                                        </span>
                                    </td>
                                </tr>

                            </table>

                        </c:when>

                        <c:otherwise>

                            <div class="alert alert-danger">
                                User profile information is not available.
                            </div>

                        </c:otherwise>

                    </c:choose>

                    <a href="${pageContext.request.contextPath}/dashboard"
                       class="btn btn-secondary">
                        Back to Dashboard
                    </a>

                </div>

            </div>

        </div>

    </div>

</div>

</body>
</html>
