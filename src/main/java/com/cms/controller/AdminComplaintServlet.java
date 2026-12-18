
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
import com.cms.service.ComplaintService;
import com.cms.dao.UserDao;
import com.cms.dao.UserDaoImpl;
import java.util.ArrayList;

@WebServlet("/admin/complaints")
public class AdminComplaintServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final ComplaintService complaintService =
            new ComplaintService();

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

        if (!"ADMIN".equalsIgnoreCase(user.getRole())) {

            response.sendError(
                    HttpServletResponse.SC_FORBIDDEN,
                    "Admin access required");
            return;
        }

        try {

            List<Complaint> complaints =
                    complaintService.getAllComplaints();

            request.setAttribute("complaints", complaints);
            java.util.List<User> staff = new ArrayList<User>();
            for (User candidate : new UserDaoImpl().findAll()) {
                if ("STAFF".equalsIgnoreCase(candidate.getRole()) && candidate.isActive()
                        && candidate.getEmail() != null
                        && candidate.getEmail().toLowerCase(java.util.Locale.ROOT).endsWith("@staff.com")) {
                    staff.add(candidate);
                }
            }
            request.setAttribute("staffMembers", staff);
            com.cms.util.CsrfToken.ensure(request.getSession());
            request.getRequestDispatcher(
                    "/WEB-INF/views/admin-complaints.jsp")
                    .forward(request, response);

        } catch (Exception e) {

            e.printStackTrace();

            request.setAttribute(
                    "error", "Unable to load complaints.");

            request.getRequestDispatcher(
                    "/WEB-INF/views/error.jsp")
                    .forward(request, response);
        }
    }
}
