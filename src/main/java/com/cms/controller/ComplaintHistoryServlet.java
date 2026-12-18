package com.cms.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.cms.model.Complaint;
import com.cms.model.ComplaintHistory;
import com.cms.model.User;
import com.cms.service.ComplaintHistoryService;
import com.cms.service.ComplaintService;

@WebServlet("/complaint/history")
public class ComplaintHistoryServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private ComplaintService complaintService;
    private ComplaintHistoryService historyService;

    @Override
    public void init() throws ServletException {
        complaintService = new ComplaintService();
        historyService = new ComplaintHistoryService();
    }

    @Override
    protected void doGet(
            HttpServletRequest request,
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

        try {

            String complaintIdValue =
                    request.getParameter("complaintId");

            if (complaintIdValue == null ||
                    complaintIdValue.trim().isEmpty()) {

                response.sendError(
                        HttpServletResponse.SC_BAD_REQUEST,
                        "Complaint ID is required.");
                return;
            }

            int complaintId = Integer.parseInt(complaintIdValue);

            if (complaintId <= 0) {
                response.sendError(
                        HttpServletResponse.SC_BAD_REQUEST,
                        "Invalid complaint ID.");
                return;
            }

            // Find the complaint
            Complaint complaint =
                    complaintService.getComplaintById(complaintId);

            if (complaint == null) {
                response.sendError(
                        HttpServletResponse.SC_NOT_FOUND,
                        "Complaint not found.");
                return;
            }

            // Check whether the user can access this complaint
            boolean isAdmin =
                    "ADMIN".equalsIgnoreCase(user.getRole());

            boolean isStaff =
                    "STAFF".equalsIgnoreCase(user.getRole());

            boolean isOwner =
                    complaint.getUserId() != null
                    && complaint.getUserId() == user.getUserId();

            if (!isAdmin && !isStaff && !isOwner) {

                response.sendError(
                        HttpServletResponse.SC_FORBIDDEN,
                        "You cannot access this complaint history.");
                return;
            }

            // Retrieve complaint history
            List<ComplaintHistory> history =
                    historyService.getComplaintHistory(complaintId);

            request.setAttribute("complaint", complaint);
            request.setAttribute("history", history);

            request.getRequestDispatcher(
                    "/WEB-INF/views/complaint-history.jsp")
                    .forward(request, response);

        } catch (NumberFormatException e) {

            response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Invalid complaint ID.");

        } catch (Exception e) {

            e.printStackTrace();

            request.setAttribute("error",
                    "Unable to load complaint history.");

            request.getRequestDispatcher(
                    "/WEB-INF/views/error.jsp")
                    .forward(request, response);
        }
    }
}
