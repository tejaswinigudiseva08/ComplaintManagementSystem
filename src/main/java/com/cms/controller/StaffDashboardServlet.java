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

@WebServlet("/staff/dashboard")
public class StaffDashboardServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private final ComplaintService complaintService = new ComplaintService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || !(session.getAttribute("loggedInUser") instanceof User)) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }
        User user = (User) session.getAttribute("loggedInUser");
        if (!"STAFF".equalsIgnoreCase(user.getRole())
                || user.getEmail() == null
                || !user.getEmail().toLowerCase(java.util.Locale.ROOT).endsWith("@staff.com")) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN, "Staff access required.");
            return;
        }
        try {
            request.setAttribute("assignedComplaints", complaintService.getAssignedComplaints(user.getUserId()));
            request.setAttribute("csrfToken", CsrfToken.ensure(session));
            request.getRequestDispatcher("/WEB-INF/views/staff-dashboard.jsp").forward(request, response);
        } catch (Exception e) {
            getServletContext().log("Unable to load staff dashboard", e);
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Unable to load staff dashboard.");
        }
    }
}
