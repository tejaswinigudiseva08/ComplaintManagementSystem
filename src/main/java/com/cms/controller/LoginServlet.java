package com.cms.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.cms.model.User;
import com.cms.service.UserService;
import com.cms.util.ValidationUtil;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private UserService userService;

    @Override
    public void init() throws ServletException {
        userService = new UserService();
    }

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        if (!ValidationUtil.isValidEmail(email)
                || !ValidationUtil.isNotEmpty(password)) {

            request.setAttribute("error",
                    "Please enter a valid email and password.");

            request.getRequestDispatcher("/login.jsp")
                   .forward(request, response);
            return;
        }

        try {

            User user = userService.loginUser(email.trim(), password);

            if (user != null && !roleMatchesEmail(user)) {
                user = null;
            }

            if (user != null) {

                HttpSession oldSession = request.getSession(false);

                if (oldSession != null) {
                    oldSession.invalidate();
                }

                HttpSession session = request.getSession(true);

                session.setAttribute("loggedInUser", user);

                if ("ADMIN".equalsIgnoreCase(user.getRole())) {

                    response.sendRedirect(
                            request.getContextPath() + "/admin/dashboard");

                } else if ("STAFF".equalsIgnoreCase(user.getRole())) {

                    response.sendRedirect(
                            request.getContextPath() + "/staff/dashboard");

                } else {

                    response.sendRedirect(
                            request.getContextPath() + "/dashboard");
                }

            } else {

                request.setAttribute("error",
                        "Invalid email or password.");

                request.getRequestDispatcher("/login.jsp")
                       .forward(request, response);
            }

        } catch (Exception e) {

            e.printStackTrace();

            request.setAttribute("error",
                    "Something went wrong during login.");

            request.getRequestDispatcher("/login.jsp")
                   .forward(request, response);
        }
    }

    private boolean roleMatchesEmail(User user) {
        if (user == null || user.getEmail() == null || user.getRole() == null) return false;
        String email = user.getEmail().trim().toLowerCase(java.util.Locale.ROOT);
        String role = user.getRole().trim().toUpperCase(java.util.Locale.ROOT);
        if ("ADMIN".equals(role)) return email.matches("^[a-z0-9._%+-]+@admin\\.com$");
        if ("STAFF".equals(role)) return email.matches("^[a-z0-9._%+-]+@staff\\.com$");
        return "USER".equals(role) && !email.endsWith("@admin.com") && !email.endsWith("@staff.com");
    }
}
