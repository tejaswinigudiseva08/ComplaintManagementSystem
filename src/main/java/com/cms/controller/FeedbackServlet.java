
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
import com.cms.model.Feedback;
import com.cms.service.ComplaintService;
import com.cms.service.FeedbackService;
import com.cms.util.CsrfToken;

@WebServlet("/feedback")
public class FeedbackServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final ComplaintService complaintService =
            new ComplaintService();

    private final FeedbackService feedbackService =
            new FeedbackService();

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

        try {
            int complaintId = Integer.parseInt(
                    request.getParameter("complaintId"));

            Complaint complaint =
                    complaintService.getComplaintById(complaintId);

            User user = (User) session.getAttribute("loggedInUser");

            if (complaint == null) {
                response.sendError(
                        HttpServletResponse.SC_NOT_FOUND,
                        "Complaint not found");
                return;
            }

            if (complaint.getUserId() == null ||
                    complaint.getUserId() != user.getUserId()) {

                response.sendError(
                        HttpServletResponse.SC_FORBIDDEN,
                        "You cannot provide feedback for this complaint");
                return;
            }

            request.setAttribute("complaint", complaint);
            request.setAttribute("complaintId", complaintId);
            request.setAttribute("csrfToken", CsrfToken.ensure(session));

            request.getRequestDispatcher(
                    "/WEB-INF/views/feedback.jsp")
                    .forward(request, response);

        } catch (NumberFormatException e) {

            response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Invalid complaint ID");

        } catch (Exception e) {

            e.printStackTrace();

            response.sendError(
                    HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                    "Unable to load feedback form");
        }
    }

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
                    "Invalid or expired security token. Refresh the form and try again.");
            return;
        }

        try {
            int complaintId = Integer.parseInt(
                    request.getParameter("complaintId"));

            int rating = Integer.parseInt(
                    request.getParameter("rating"));

            String comments = request.getParameter("comments");

            Complaint complaint =
                    complaintService.getComplaintById(complaintId);

            if (complaint == null ||
                    complaint.getUserId() == null ||
                    complaint.getUserId() != user.getUserId()) {

                response.sendError(
                        HttpServletResponse.SC_FORBIDDEN,
                        "Invalid complaint access");
                return;
            }

            Feedback feedback = new Feedback();

            feedback.setComplaintId(complaintId);
            feedback.setUserId(user.getUserId());
            feedback.setRating(rating);
            feedback.setComments(comments);

            feedbackService.submitFeedback(feedback);

            response.sendRedirect(
                    request.getContextPath() + "/complaint/list");

        } catch (NumberFormatException e) {

            response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Invalid complaint ID or rating");

        } catch (Exception e) {

            e.printStackTrace();

            response.sendError(
                    HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                    "Unable to submit feedback");
        }
    }
}
