
package com.cms.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.cms.exceptions.ResourceNotFoundException;
import com.cms.model.Complaint;
import com.cms.model.User;
import com.cms.service.ComplaintService;

@WebServlet("/complaint/track")
public class ComplaintTrackingServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private ComplaintService complaintService;

    @Override
    public void init() throws ServletException {
        complaintService = new ComplaintService();
    }

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        // Show the tracking form (login required by AuthenticationFilter).
        request.getRequestDispatcher(
                "/WEB-INF/views/track-complaint.jsp")
                .forward(request, response);
    }

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String trackingId = request.getParameter("trackingId");

        if (trackingId == null || trackingId.trim().isEmpty()) {

            request.setAttribute("error",
                    "Please enter your complaint tracking ID.");

            request.getRequestDispatcher(
                    "/WEB-INF/views/track-complaint.jsp")
                    .forward(request, response);
            return;
        }

        try {

            trackingId = trackingId.trim();

            Complaint complaint = null;

            try {
                if (trackingId.matches("\\d+")) {
                    // User typed the numeric Complaint ID
                    complaint = complaintService.getComplaintById(
                            Integer.parseInt(trackingId));
                } else {
                    // User typed the Tracking ID (e.g. CMS-AB12CD34)
                    complaint = complaintService.trackComplaint(
                            trackingId.toUpperCase());
                }
            } catch (ResourceNotFoundException notFound) {
                complaint = null;
            }

            if (complaint == null) {

                request.setAttribute("error",
                        "No complaint found with this ID.");

                request.getRequestDispatcher(
                        "/WEB-INF/views/track-complaint.jsp")
                        .forward(request, response);
                return;
            }

            // Only the owner or authorized staff/admin can view details.
            HttpSession session = request.getSession(false);

            User user = null;

            if (session != null &&
                    session.getAttribute("loggedInUser") instanceof User) {

                user = (User) session.getAttribute("loggedInUser");
            }

            boolean isOwner = user != null
                    && complaint.getUserId() != null
                    && complaint.getUserId() == user.getUserId();

            boolean isAdmin = user != null
                    && "ADMIN".equalsIgnoreCase(user.getRole());

            boolean isStaff = user != null
                    && "STAFF".equalsIgnoreCase(user.getRole());

            if (!isOwner && !isAdmin && !isStaff) {

                request.setAttribute("error",
                        "This complaint belongs to a different account. Please log in with the account that submitted it.");

                request.getRequestDispatcher(
                        "/WEB-INF/views/track-complaint.jsp")
                        .forward(request, response);
                return;
            }

            request.setAttribute("complaint", complaint);

            request.getRequestDispatcher(
                    "/WEB-INF/views/track-complaint.jsp")
                    .forward(request, response);

        } catch (Exception e) {

            e.printStackTrace();

            request.setAttribute("error",
                    "Unable to track your complaint. Please try again.");

            request.getRequestDispatcher(
                    "/WEB-INF/views/track-complaint.jsp")
                    .forward(request, response);
        }
    }
}
