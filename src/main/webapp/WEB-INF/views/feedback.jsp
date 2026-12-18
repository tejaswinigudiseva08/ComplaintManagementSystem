
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Complaint Feedback</title>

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
                    <h3>Submit Feedback</h3>
                </div>

                <div class="card-body">

                    <p class="text-muted">
                        Please share your experience with our complaint
                        resolution process.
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

                    <form action="${pageContext.request.contextPath}/feedback"
                          method="post">

                        <input type="hidden" name="complaintId" value="${complaintId}">
                        <input type="hidden" name="csrfToken" value="${csrfToken}">

                        <div class="mb-3">

                            <label class="form-label">
                                Rate Your Experience
                            </label>

                            <select name="rating"
                                    class="form-select"
                                    required>

                                <option value="">Select Rating</option>

                                <option value="5">5 - Excellent</option>

                                <option value="4">4 - Very Good</option>

                                <option value="3">3 - Good</option>

                                <option value="2">2 - Average</option>

                                <option value="1">1 - Poor</option>

                            </select>

                        </div>

                        <div class="mb-3">

                            <label class="form-label">
                                Comments
                            </label>

                            <textarea name="comments"
                                      class="form-control"
                                      rows="5"
                                      maxlength="1000"
                                      placeholder="Write your feedback here..."></textarea>

                        </div>

                        <button type="submit"
                                class="btn btn-success">
                            Submit Feedback
                        </button>

                        <a href="${pageContext.request.contextPath}/complaint/list"
                           class="btn btn-secondary">
                            Back to Complaints
                        </a>

                    </form>

                </div>

            </div>

        </div>

    </div>

</div>

</body>
</html>
