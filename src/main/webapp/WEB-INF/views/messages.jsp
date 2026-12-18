
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Complaint Messages</title>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
      rel="stylesheet">

<link rel="stylesheet" href="${pageContext.request.contextPath}/css/purple-theme.css?v=1">
</head>

<body class="bg-light">

<div class="container mt-5">

    <div class="card shadow">

        <div class="card-header bg-primary text-white">
            <h3>Complaint Messages</h3>
        </div>

        <div class="card-body">

            <c:if test="${not empty error}">
                <div class="alert alert-danger">
                    <c:out value="${error}"/>
                </div>
            </c:if>

            <h5>Conversation</h5>

            <c:choose>

                <c:when test="${not empty messages}">

                    <div class="border rounded p-3 mb-4 bg-white">

                        <c:forEach var="message" items="${messages}">

                            <div class="card mb-3">

                                <div class="card-body">

                                    <p>
                                        <strong>Sender ID:</strong>
                                        <c:out value="${message.senderId}"/>
                                    </p>

                                    <p>
                                        <strong>Message:</strong>
                                        <c:out value="${message.message}"/>
                                    </p>

                                    <p>
                                        <strong>Date:</strong>
                                        <c:out value="${message.sentAt}"/>
                                    </p>

                                    <p>
                                        <strong>Status:</strong>

                                        <c:choose>

                                            <c:when test="${message.read}">
                                                <span class="badge bg-success">
                                                    Read
                                                </span>
                                            </c:when>

                                            <c:otherwise>
                                                <span class="badge bg-warning text-dark">
                                                    Unread
                                                </span>
                                            </c:otherwise>

                                        </c:choose>

                                    </p>

                                    <c:if test="${not message.read and message.receiverId == currentUserId}">

                                        <form action="${pageContext.request.contextPath}/messages/mark-read"
                                              method="post">

                                            <input type="hidden" name="messageId" value="${message.messageId}">
                                            <input type="hidden" name="complaintId" value="${complaintId}">
                                            <input type="hidden" name="csrfToken" value="${csrfToken}">

                                            <button type="submit"
                                                    class="btn btn-sm btn-outline-primary">
                                                Mark as Read
                                            </button>

                                        </form>

                                    </c:if>

                                </div>

                            </div>

                        </c:forEach>

                    </div>

                </c:when>

                <c:otherwise>

                    <div class="alert alert-info">
                        No messages available for this complaint.
                    </div>

                </c:otherwise>

            </c:choose>

            <hr>

            <h5>Send a Message</h5>

            <form action="${pageContext.request.contextPath}/messages/send"
                  method="post">

                <input type="hidden" name="complaintId" value="${complaintId}">
                <input type="hidden" name="csrfToken" value="${csrfToken}">
                <div class="mb-3">

                    <label class="form-label">
                        Your Message
                    </label>

                    <textarea name="message"
                              class="form-control"
                              rows="4"
                              placeholder="Type your message here..."
                              maxlength="2000"
                              required></textarea>

                </div>

                <button type="submit" class="btn btn-success">
                    Send Message
                </button>

            </form>

            <a href="${pageContext.request.contextPath}/complaint/list"
               class="btn btn-secondary mt-3">
                Back to Complaints
            </a>

        </div>

    </div>

</div>

</body>
</html>
