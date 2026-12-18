package com.cms.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.cms.exceptions.DuplicateResourceException;
import com.cms.model.User;
import com.cms.service.UserService;
import com.cms.util.ValidationUtil;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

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

        String fullName = request.getParameter("fullName");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");
        String password = request.getParameter("password");

        if (!ValidationUtil.isNotEmpty(fullName)
                || !ValidationUtil.isValidEmail(email)
                || !ValidationUtil.isValidPhone(phone)
                || !ValidationUtil.isValidPassword(password)) {

            request.setAttribute("error",
                    "Please enter valid registration details.");

            request.getRequestDispatcher("/register.jsp")
                   .forward(request, response);
            return;
        }

        String normalizedEmail = email.trim().toLowerCase(java.util.Locale.ROOT);
        if (normalizedEmail.endsWith("@admin.com") || normalizedEmail.endsWith("@staff.com")) {
            request.setAttribute("error",
                    "Admin and Staff email addresses can only be created by an administrator.");
            request.getRequestDispatcher("/register.jsp").forward(request, response);
            return;
        }

        try {

            User user = new User();

            user.setFullName(fullName.trim());
            user.setEmail(normalizedEmail);
            user.setPhone(phone.trim());
            user.setPassword(password);
            user.setRole("USER");
            user.setActive(true);

            boolean registered = userService.registerUser(user);

            if (registered) {

                request.setAttribute("success",
                        "Registration successful! Please log in.");

                request.getRequestDispatcher("/login.jsp")
                       .forward(request, response);

            } else {

                request.setAttribute("error",
                        "Email already exists or registration failed.");

                request.getRequestDispatcher("/register.jsp")
                       .forward(request, response);
            }

        } catch (DuplicateResourceException e) {

            request.setAttribute("error",
                    "This email is already registered. Please log in.");

            request.getRequestDispatcher("/register.jsp")
                   .forward(request, response);

        } catch (IllegalArgumentException e) {

            request.setAttribute("error", e.getMessage());

            request.getRequestDispatcher("/register.jsp")
                   .forward(request, response);

        } catch (Exception e) {

            e.printStackTrace();

            request.setAttribute("error",
                    "Something went wrong during registration.");

            request.getRequestDispatcher("/register.jsp")
                   .forward(request, response);
        }
    }
}
