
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

@WebServlet("/admin/complaint/update-status")
public class UpdateComplaintStatusServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final ComplaintService complaintService =
            new ComplaintService();

    @Override
    protected void doPost(HttpServletRequest request,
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

        if (!"ADMIN".equalsIgnoreCase(user.getRole()) || user.getEmail() == null
                || !user.getEmail().toLowerCase(java.util.Locale.ROOT).endsWith("@admin.com")) {

            response.sendError(
                    HttpServletResponse.SC_FORBIDDEN,
                    "Admin access required");
            return;
        }

        if (!com.cms.util.CsrfToken.isValid(session, request.getParameter("csrfToken"))) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN, "Invalid security token. Refresh and try again.");
            return;
        }

        try {

            int complaintId = Integer.parseInt(
                    request.getParameter("complaintId"));

            String status = request.getParameter("status");

            if (complaintId <= 0 || status == null ||
                    status.trim().isEmpty()) {

                response.sendError(
                        HttpServletResponse.SC_BAD_REQUEST,
                        "Invalid complaint details");
                return;
            }

            boolean updated =
                    complaintService.updateComplaintStatus(
                            complaintId, status.trim());

            if (updated) {

                response.sendRedirect(
                        request.getContextPath()
                        + "/admin/complaints");

            } else {

                response.sendError(
                        HttpServletResponse.SC_NOT_FOUND,
                        "Complaint status could not be updated");
            }

        } catch (NumberFormatException e) {

            response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Invalid complaint ID");

        } catch (Exception e) {

            e.printStackTrace();

            response.sendError(
                    HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                    "Unable to update complaint status");
        }
    }
}
