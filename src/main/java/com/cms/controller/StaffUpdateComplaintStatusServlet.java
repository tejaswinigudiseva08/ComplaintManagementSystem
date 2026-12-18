package com.cms.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import com.cms.model.User;
import com.cms.service.ComplaintService;
import com.cms.util.CsrfToken;

@WebServlet("/staff/complaint/update-status")
public class StaffUpdateComplaintStatusServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private final ComplaintService complaintService = new ComplaintService();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || !(session.getAttribute("loggedInUser") instanceof User)) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }
        User user = (User) session.getAttribute("loggedInUser");
        if (!"STAFF".equalsIgnoreCase(user.getRole()) || user.getEmail() == null
                || !user.getEmail().toLowerCase(java.util.Locale.ROOT).endsWith("@staff.com")) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN, "Staff access required.");
            return;
        }
        if (!CsrfToken.isValid(session, request.getParameter("csrfToken"))) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN, "Invalid security token. Refresh and try again.");
            return;
        }
        try {
            int complaintId = Integer.parseInt(request.getParameter("complaintId"));
            String status = request.getParameter("status");
            if (!complaintService.updateAssignedComplaintStatus(complaintId, user.getUserId(), status)) {
                response.sendError(HttpServletResponse.SC_FORBIDDEN, "This complaint is not assigned to you.");
                return;
            }
            response.sendRedirect(request.getContextPath() + "/staff/dashboard");
        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid complaint ID.");
        } catch (IllegalArgumentException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, e.getMessage());
        } catch (Exception e) {
            getServletContext().log("Unable to update assigned complaint", e);
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Unable to update complaint.");
        }
    }
}
