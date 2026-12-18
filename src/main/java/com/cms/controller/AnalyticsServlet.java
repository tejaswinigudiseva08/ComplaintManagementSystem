
package com.cms.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.cms.model.User;
import com.cms.model.Complaint;
import com.cms.service.ComplaintService;

@WebServlet("/analytics")
public class AnalyticsServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final ComplaintService complaintService =
            new ComplaintService();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
                !(session.getAttribute("loggedInUser") instanceof User)) {

            response.sendRedirect(
                    request.getContextPath() + "/login.jsp");
            return;
        }

        User user = (User) session.getAttribute("loggedInUser");

        if (!"ADMIN".equalsIgnoreCase(user.getRole())) {

            response.sendError(
                    HttpServletResponse.SC_FORBIDDEN,
                    "Admin access required");
            return;
        }

        try {

            List<Complaint> complaints =
                    complaintService.getAllComplaints();

            int totalComplaints = complaints.size();
            int resolvedComplaints = 0;
            int pendingComplaints = 0;
            int inProgressComplaints = 0;

            for (Complaint complaint : complaints) {

                String status = complaint.getStatus();

                if ("RESOLVED".equalsIgnoreCase(status)) {

                    resolvedComplaints++;

                } else if ("IN_PROGRESS".equalsIgnoreCase(status)) {

                    inProgressComplaints++;

                } else {

                    pendingComplaints++;
                }
            }

            request.setAttribute(
                    "totalComplaints", totalComplaints);

            request.setAttribute(
                    "resolvedComplaints", resolvedComplaints);

            request.setAttribute(
                    "pendingComplaints", pendingComplaints);

            request.setAttribute(
                    "inProgressComplaints", inProgressComplaints);

            request.getRequestDispatcher(
                    "/WEB-INF/views/analytics.jsp")
                    .forward(request, response);

        } catch (Exception e) {

            e.printStackTrace();

            request.setAttribute(
                    "error", "Unable to load analytics.");

            request.getRequestDispatcher(
                    "/WEB-INF/views/error.jsp")
                    .forward(request, response);
        }
    }
}
