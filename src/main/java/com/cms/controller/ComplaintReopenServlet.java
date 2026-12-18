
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

@WebServlet("/complaint/reopen")
public class ComplaintReopenServlet extends HttpServlet {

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

        try {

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

            if (!isOwner) {
                response.sendError(
                        HttpServletResponse.SC_FORBIDDEN,
                        "You cannot reopen this complaint");
                return;
            }

            if (!"RESOLVED".equalsIgnoreCase(
                    complaint.getStatus())) {

                response.sendError(
                        HttpServletResponse.SC_BAD_REQUEST,
                        "Only resolved complaints can be reopened");
                return;
            }

            boolean reopened =
                    complaintService.reopenComplaint(complaintId);

            if (reopened) {

                response.sendRedirect(
                        request.getContextPath()
                        + "/complaint/details?complaintId="
                        + complaintId);

            } else {

                response.sendError(
                        HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                        "Unable to reopen complaint");
            }

        } catch (NumberFormatException e) {

            response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Invalid complaint ID");

        } catch (Exception e) {

            e.printStackTrace();

            response.sendError(
                    HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                    "Error while reopening complaint");
        }
    }
}
