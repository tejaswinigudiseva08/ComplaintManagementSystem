package com.cms.controller;

import com.cms.dao.CategoryDaoImpl;
import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.cms.model.Complaint;
import com.cms.model.User;
import com.cms.service.ComplaintService;

@WebServlet("/complaint/submit")
public class ComplaintSubmitServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private ComplaintService complaintService;

    @Override
    public void init() throws ServletException {
        complaintService = new ComplaintService();
    }

    @Override
    protected void doPost(
            HttpServletRequest request,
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

            String subject = request.getParameter("subject");
            String description = request.getParameter("description");
            String categoryValue = request.getParameter("categoryId");

            // Validate required fields
            if (subject == null || subject.trim().isEmpty()
                    || description == null || description.trim().isEmpty()
                    || categoryValue == null || categoryValue.trim().isEmpty()) {

                request.setAttribute("error",
                        "Please fill in all required fields.");

                request.setAttribute("categories",
                        new CategoryDaoImpl().findAll());

                request.getRequestDispatcher(
                        "/WEB-INF/views/complaint-form.jsp")
                        .forward(request, response);
                return;
            }

            // Convert category ID into integer
            int categoryId = Integer.parseInt(categoryValue);

            if (categoryId <= 0) {
                throw new IllegalArgumentException("Invalid category ID");
            }

            // Create Complaint object
            Complaint complaint = new Complaint();

            complaint.setUserId(user.getUserId());
            complaint.setSubject(subject.trim());
            complaint.setDescription(description.trim());
            complaint.setCategoryId(categoryId);
            complaint.setAnonymous(false);

            // Submit complaint through service layer
            boolean submitted =
                    complaintService.submitComplaint(complaint);

            if (submitted) {

                response.sendRedirect(
                        request.getContextPath() + "/complaint/list");

            } else {

                request.setAttribute("error",
                        "Unable to submit your complaint.");

                request.setAttribute("categories",
                        new CategoryDaoImpl().findAll());

                request.getRequestDispatcher(
                        "/WEB-INF/views/complaint-form.jsp")
                        .forward(request, response);
            }

        } catch (IllegalArgumentException e) {

            request.setAttribute("error",
                    "Please enter valid complaint details.");

            request.setAttribute("categories",
                    new CategoryDaoImpl().findAll());

            request.getRequestDispatcher(
                    "/WEB-INF/views/complaint-form.jsp")
                    .forward(request, response);

        } catch (Exception e) {

            e.printStackTrace();

            request.setAttribute("error",
                    "Something went wrong while submitting your complaint.");

            request.setAttribute("categories",
                    new CategoryDaoImpl().findAll());

            request.getRequestDispatcher(
                    "/WEB-INF/views/complaint-form.jsp")
                    .forward(request, response);
        }
    }
}
