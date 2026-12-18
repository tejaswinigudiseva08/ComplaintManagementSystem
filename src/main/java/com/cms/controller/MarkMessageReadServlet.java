
package com.cms.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.cms.model.User;
import com.cms.model.Complaint;
import com.cms.service.ComplaintService;
import com.cms.service.ComplaintMessageService;
import com.cms.util.CsrfToken;

@WebServlet("/messages/mark-read")
public class MarkMessageReadServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final ComplaintService complaintService =
            new ComplaintService();

    private final ComplaintMessageService messageService =
            new ComplaintMessageService();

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

        if (!CsrfToken.isValid(session, request.getParameter("csrfToken"))) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN,
                    "Invalid or expired security token. Refresh the conversation and try again.");
            return;
        }

        try {

            int messageId = Integer.parseInt(
                    request.getParameter("messageId"));

            int complaintId = Integer.parseInt(
                    request.getParameter("complaintId"));

            if (messageId <= 0 || complaintId <= 0) {
                response.sendError(
                        HttpServletResponse.SC_BAD_REQUEST,
                        "Invalid message details");
                return;
            }

            Complaint complaint =
                    complaintService.getComplaintById(complaintId);

            if (complaint == null) {
                response.sendError(
                        HttpServletResponse.SC_NOT_FOUND,
                        "Complaint not found");
                return;
            }

            boolean isOwner =
                    complaint.getUserId() != null &&
                    complaint.getUserId() == user.getUserId();

            boolean isAdminOrStaff =
                    "ADMIN".equalsIgnoreCase(user.getRole()) ||
                    "STAFF".equalsIgnoreCase(user.getRole());

            if (!isOwner && !isAdminOrStaff) {
                response.sendError(
                        HttpServletResponse.SC_FORBIDDEN,
                        "Access denied");
                return;
            }

            boolean updated =
                    messageService.markMessageAsRead(messageId);

            if (updated) {
                response.sendRedirect(
                        request.getContextPath()
                        + "/messages?complaintId=" + complaintId);
            } else {
                response.sendError(
                        HttpServletResponse.SC_NOT_FOUND,
                        "Message could not be updated");
            }

        } catch (NumberFormatException e) {

            response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Invalid message ID");

        } catch (Exception e) {

            e.printStackTrace();

            response.sendError(
                    HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                    "Unable to update message");
        }
    }
}
