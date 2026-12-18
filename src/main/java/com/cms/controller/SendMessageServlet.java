
package com.cms.controller;

import com.cms.dao.UserDaoImpl;
import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.cms.model.User;
import com.cms.model.Complaint;
import com.cms.model.ComplaintMessage;
import com.cms.service.ComplaintService;
import com.cms.service.ComplaintMessageService;
import com.cms.util.CsrfToken;

@WebServlet("/messages/send")
public class SendMessageServlet extends HttpServlet {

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

            int complaintId = Integer.parseInt(
                    request.getParameter("complaintId"));

            String messageText = request.getParameter("message");

            if (complaintId <= 0 ||
                    messageText == null ||
                    messageText.trim().isEmpty()) {

                request.setAttribute(
                        "error", "Please provide valid message details.");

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
                        "You are not allowed to send messages");
                return;
            }

            // The owner writes to an admin; admin/staff write to the owner
            Integer receiverId = null;

            if (!isOwner) {
                receiverId = complaint.getUserId();
            } else {
                for (User other : new UserDaoImpl().findAll()) {
                    if ("ADMIN".equalsIgnoreCase(other.getRole())
                            && other.isActive()) {
                        receiverId = other.getUserId();
                        break;
                    }
                }
            }

            if (receiverId == null) {
                response.sendError(
                        HttpServletResponse.SC_CONFLICT,
                        "No recipient is available for this complaint");
                return;
            }

            ComplaintMessage message = new ComplaintMessage();

            message.setComplaintId(complaintId);
            message.setSenderId(user.getUserId());
            message.setReceiverId(receiverId);
            message.setMessage(messageText.trim());

            boolean saved = messageService.sendMessage(message);

            if (saved) {
                response.sendRedirect(
                        request.getContextPath()
                        + "/messages?complaintId=" + complaintId);
            } else {
                response.sendError(
                        HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                        "Unable to send message");
            }

        } catch (NumberFormatException e) {

            response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Invalid complaint ID");

        } catch (Exception e) {

            e.printStackTrace();

            response.sendError(
                    HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                    "Error while sending message");
        }
    }
}
