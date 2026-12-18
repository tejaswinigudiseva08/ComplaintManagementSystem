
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
import com.cms.model.ComplaintMessage;
import com.cms.service.ComplaintService;
import com.cms.service.ComplaintMessageService;
import com.cms.util.CsrfToken;

@WebServlet("/messages")
public class MessageServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final ComplaintService complaintService =
            new ComplaintService();

    private final ComplaintMessageService messageService =
            new ComplaintMessageService();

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
        request.setAttribute("csrfToken", CsrfToken.ensure(session));

        try {

            // No complaint chosen (dashboard link): let the user pick one
            String idParam = request.getParameter("complaintId");

            if (idParam == null || idParam.trim().isEmpty()) {
                boolean staff =
                        "ADMIN".equalsIgnoreCase(user.getRole()) ||
                        "STAFF".equalsIgnoreCase(user.getRole());

                request.setAttribute("complaints", staff
                        ? complaintService.getAllComplaints()
                        : complaintService.getUserComplaints(user.getUserId()));

                request.getRequestDispatcher(
                        "/WEB-INF/views/message-list.jsp")
                        .forward(request, response);
                return;
            }

            int complaintId = Integer.parseInt(
                    request.getParameter("complaintId"));

            if (complaintId <= 0) {
                response.sendError(
                        HttpServletResponse.SC_BAD_REQUEST,
                        "Invalid complaint ID");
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
                        "You are not allowed to view these messages");
                return;
            }

            List<ComplaintMessage> messages =
                    messageService.getMessages(complaintId);

            request.setAttribute("complaint", complaint);
            request.setAttribute("messages", messages);
            request.setAttribute("complaintId", complaintId);
            request.setAttribute("currentUserId", user.getUserId());

            request.getRequestDispatcher(
                    "/WEB-INF/views/messages.jsp")
                    .forward(request, response);

        } catch (NumberFormatException e) {

            response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Invalid complaint ID");

        } catch (Exception e) {

            e.printStackTrace();

            request.setAttribute(
                    "error", "Unable to load messages.");

            request.getRequestDispatcher(
                    "/WEB-INF/views/error.jsp")
                    .forward(request, response);
        }
    }
}
