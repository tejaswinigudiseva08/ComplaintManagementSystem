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

@WebServlet("/admin/complaint/delete")
public class AdminDeleteComplaintServlet extends HttpServlet {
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
        if (!"ADMIN".equalsIgnoreCase(user.getRole())) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN, "Admin access required");
            return;
        }
        if (!CsrfToken.isValid(session, request.getParameter("csrfToken"))) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN, "Invalid security token");
            return;
        }

        String idValue = request.getParameter("complaintId");
        try {
            int complaintId = Integer.parseInt(idValue);
            boolean deleted = complaintService.deleteResolvedComplaint(complaintId);
            if (deleted) {
                session.setAttribute("adminSuccess", "Resolved complaint deleted successfully.");
            } else {
                session.setAttribute("adminError", "Complaint was not found or is not RESOLVED. Only resolved complaints can be deleted.");
            }
        } catch (NumberFormatException e) {
            session.setAttribute("adminError", "Invalid complaint ID.");
        } catch (IllegalArgumentException e) {
            session.setAttribute("adminError", e.getMessage());
        } catch (Exception e) {
            getServletContext().log("Unable to delete resolved complaint", e);
            session.setAttribute("adminError", "Unable to delete complaint. Check related database constraints and server logs.");
        }
        response.sendRedirect(request.getContextPath() + "/admin/complaints");
    }
}
