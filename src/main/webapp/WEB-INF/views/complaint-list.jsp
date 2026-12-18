
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List" %>
<%@ page import="com.cms.model.Complaint" %>

<%
    List<Complaint> complaints =
            (List<Complaint>) request.getAttribute("complaints");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>My Complaints - CMS</title>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
      rel="stylesheet">

<link rel="stylesheet" href="${pageContext.request.contextPath}/css/purple-theme.css?v=1">
</head>

<body>

<nav class="navbar navbar-dark bg-primary">
    <div class="container">
        <a class="navbar-brand"
           href="<%= request.getContextPath() %>/dashboard">
            Complaint Management System
        </a>

        <a href="<%= request.getContextPath() %>/logout"
           class="btn btn-danger btn-sm">Logout</a>
    </div>
</nav>

<div class="container mt-5">

    <div class="d-flex justify-content-between align-items-center mb-4">
        <h2>My Complaints</h2>

        <a href="<%= request.getContextPath() %>/categories"
           class="btn btn-primary">
            Submit New Complaint
        </a>
    </div>

    <% if (complaints == null || complaints.isEmpty()) { %>

        <div class="alert alert-info text-center">
            You have not submitted any complaints yet.
        </div>

    <% } else { %>

        <div class="table-responsive">

            <table class="table table-bordered table-striped">

                <thead class="table-dark">
                    <tr>
                        <th>Complaint ID</th>
                        <th>Tracking ID</th>
                        <th>Subject</th>
                        <th>Status</th>
                        <th>Submitted Date</th>
                        <th>Action</th>
                    </tr>
                </thead>

                <tbody>

                <% for (Complaint complaint : complaints) { %>

                    <tr>
                        <td><%= complaint.getComplaintId() %></td>

                        <td><%= complaint.getTrackingId() %></td>

                        <td><%= complaint.getSubject() %></td>

                        <td>
                            <span class="badge bg-primary">
                                <%= complaint.getStatus() %>
                            </span>
                        </td>

                        <td>
                            <%= complaint.getCreatedAt() != null
                                    ? complaint.getCreatedAt() : "N/A" %>
                        </td>

                        <td>
                            <a class="btn btn-sm btn-info"
                               href="<%= request.getContextPath() %>/complaint/details?complaintId=<%= complaint.getComplaintId() %>">
                                View
                            </a>

                            <a class="btn btn-sm btn-secondary"
                               href="<%= request.getContextPath() %>/complaint/history?complaintId=<%= complaint.getComplaintId() %>">
                                History
                            </a>
                        </td>
                    </tr>

                <% } %>

                </tbody>

            </table>

        </div>

    <% } %>

    <a href="<%= request.getContextPath() %>/dashboard"
       class="btn btn-secondary mt-3">
        Back to Dashboard
    </a>

</div>

</body>
</html>
