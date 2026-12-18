package com.cms.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import com.cms.model.User;
import com.cms.dao.UserDaoImpl;
import com.cms.service.ComplaintService;
import com.cms.util.CsrfToken;

@WebServlet("/admin/complaint/assign")
public class AssignComplaintServlet extends HttpServlet {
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
        User admin = (User) session.getAttribute("loggedInUser");
        if (!"ADMIN".equalsIgnoreCase(admin.getRole()) || admin.getEmail() == null
                || !admin.getEmail().toLowerCase(java.util.Locale.ROOT).endsWith("@admin.com")) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN, "Admin access required.");
            return;
        }
        if (!CsrfToken.isValid(session, request.getParameter("csrfToken"))) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN, "Invalid security token. Refresh and try again.");
            return;
        }
        try {
            int complaintId = Integer.parseInt(request.getParameter("complaintId"));
            int staffId = Integer.parseInt(request.getParameter("staffId"));
            User staff = new UserDaoImpl().findById(staffId);
            if (staff == null || !"STAFF".equalsIgnoreCase(staff.getRole()) || !staff.isActive()
                    || staff.getEmail() == null
                    || !staff.getEmail().toLowerCase(java.util.Locale.ROOT).endsWith("@staff.com")) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Select a valid active staff account.");
                return;
            }
            complaintService.assignComplaint(complaintId, staffId, admin.getUserId());
            response.sendRedirect(request.getContextPath() + "/admin/complaints");
        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid complaint or staff ID.");
        } catch (Exception e) {
            getServletContext().log("Unable to assign complaint", e);
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Unable to assign complaint.");
        }
    }
}
