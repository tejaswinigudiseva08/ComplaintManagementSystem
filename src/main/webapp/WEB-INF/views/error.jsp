
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Error - Complaint Management System</title>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
      rel="stylesheet">

<link rel="stylesheet" href="${pageContext.request.contextPath}/css/purple-theme.css?v=1">
</head>

<body class="bg-light">

<div class="container mt-5">

    <div class="row justify-content-center">

        <div class="col-md-7">

            <div class="card shadow">

                <div class="card-header bg-danger text-white">
                    <h3>Something Went Wrong!</h3>
                </div>

                <div class="card-body text-center">

                    <h1 class="text-danger">Error</h1>

                    <p class="fs-5">
                        We are sorry. An unexpected problem occurred.
                    </p>

                    <div class="alert alert-warning">

                        <c:choose>

                            <c:when test="${not empty errorMessage or not empty error}">
                                <c:out value="${not empty errorMessage ? errorMessage : error}"/>
                            </c:when>

                            <c:otherwise>
                                Please try again later.
                            </c:otherwise>

                        </c:choose>

                    </div>

                    <a href="${pageContext.request.contextPath}/index.jsp"
                       class="btn btn-primary">
                        Go to Home
                    </a>

                    <a href="${pageContext.request.contextPath}/login.jsp"
                       class="btn btn-secondary">
                        Login
                    </a>

                </div>

            </div>

        </div>

    </div>

</div>

</body>
</html>
