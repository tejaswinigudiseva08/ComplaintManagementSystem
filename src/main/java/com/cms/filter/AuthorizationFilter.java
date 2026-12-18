
package com.cms.filter;

import java.io.IOException;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.cms.exceptions.UnauthorizedException;
import com.cms.model.User;

@WebFilter(urlPatterns = {
    "/admin/*",
    "/analytics"
})

public class AuthorizationFilter implements Filter {

    @Override
    public void init(FilterConfig config) throws ServletException {
        System.out.println("Authorization Filter Initialized");
    }

    @Override
    public void doFilter(
            ServletRequest request,
            ServletResponse response,
            FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req =
                (HttpServletRequest) request;

        HttpServletResponse res =
                (HttpServletResponse) response;

        HttpSession session = req.getSession(false);

        try {

            // Check session
            if (session == null || session.getAttribute("loggedInUser") == null) {
                res.sendRedirect(req.getContextPath() + "/login.jsp");
                return;
            }

            // Get logged-in user
            Object loggedInUser =
                    session.getAttribute("loggedInUser");

            if (!(loggedInUser instanceof User)) {
                throw new UnauthorizedException(
                        "Invalid user session!");
            }

            User user = (User) loggedInUser;

            // Check ADMIN role
            if (!"ADMIN".equalsIgnoreCase(user.getRole()) || user.getEmail() == null
                    || !user.getEmail().toLowerCase(java.util.Locale.ROOT).endsWith("@admin.com")) {
                throw new UnauthorizedException(
                        "You are not authorized to access this page!");
            }

            // ADMIN is authorized
            chain.doFilter(request, response);

        } catch (UnauthorizedException e) {

            // Return 403 Forbidden
            res.sendError(
                    HttpServletResponse.SC_FORBIDDEN,
                    e.getMessage()
            );
        }
    }

    @Override
    public void destroy() {
        System.out.println("Authorization Filter Destroyed");
    }
}
