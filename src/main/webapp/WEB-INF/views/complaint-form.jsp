
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List" %>
<%@ page import="com.cms.model.Category" %>
<%@ page import="com.cms.model.User" %>

<%
    User user = (User) session.getAttribute("loggedInUser");

    if (user == null) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }

    List<Category> categories =
            (List<Category>) request.getAttribute("categories");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Submit Complaint - CMS</title>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
      rel="stylesheet">

<link rel="stylesheet" href="${pageContext.request.contextPath}/css/purple-theme.css?v=1">
</head>

<body>

<nav class="navbar navbar-dark bg-primary">
    <div class="container">
        <a class="navbar-brand" href="<%= request.getContextPath() %>/dashboard">
            Complaint Management System
        </a>

        <a href="<%= request.getContextPath() %>/logout"
           class="btn btn-danger btn-sm">Logout</a>
    </div>
</nav>

<div class="container mt-5 mb-5">

    <div class="card shadow mx-auto" style="max-width: 700px;">

        <div class="card-header bg-primary text-white">
            <h4 class="mb-0">Submit New Complaint</h4>
        </div>

        <div class="card-body">

            <%
                String error = (String) request.getAttribute("errorMessage");
                if (error == null) { error = (String) request.getAttribute("error"); }
                if (error != null) {
            %>
                <div class="alert alert-danger">
                    <%= error %>
                </div>
            <%
                }
            %>

            <form action="<%= request.getContextPath() %>/complaint/submit"
                  method="post">

                <div class="mb-3">
                    <label class="form-label">Complaint Subject</label>

                    <input type="text"
                           name="subject"
                           class="form-control"
                           placeholder="Enter complaint subject"
                           maxlength="200"
                           required>
                </div>

                <div class="mb-3">
                    <label class="form-label">Complaint Category</label>

                    <select name="categoryId"
                            class="form-select"
                            required>

                        <option value="">-- Select Category --</option>

                        <%
                            if (categories != null) {
                                for (Category category : categories) {
                                    if (category.isActive()) {
                        %>
                            <option value="<%= category.getCategoryId() %>">
                                <%= category.getCategoryName() %>
                            </option>
                        <%
                                    }
                                }
                            }
                        %>

                    </select>
                </div>

                <div class="mb-3">
                    <label class="form-label">Complaint Description</label>

                    <textarea name="description"
                              class="form-control"
                              rows="6"
                              placeholder="Explain your complaint in detail"
                              required></textarea>
                </div>

                <div class="alert alert-info">
                    Please provide accurate details so the concerned
                    department can resolve your complaint.
                </div>

                <div class="d-flex justify-content-between">

                    <a href="<%= request.getContextPath() %>/dashboard"
                       class="btn btn-secondary">
                        Back
                    </a>

                    <button type="submit" class="btn btn-primary">
                        Submit Complaint
                    </button>

                </div>

            </form>

        </div>
    </div>

</div>

</body>
</html>
