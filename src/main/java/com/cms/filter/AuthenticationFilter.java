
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

@WebFilter(urlPatterns = {
    "/dashboard",
    "/admin/*",
    "/complaint/*",
    "/profile",
    "/notifications",
    "/messages",
    "/messages/*",
    "/notification/*",
    "/categories",
    "/feedback",
    "/analytics"
})

public class AuthenticationFilter implements Filter {

    @Override
    public void init(FilterConfig config) throws ServletException {
        System.out.println("Authentication Filter Initialized");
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

            // Check whether user is logged in
            if (session == null ||
                session.getAttribute("loggedInUser") == null) {

                throw new UnauthorizedException(
                        "Please login to access this page!");
            }

            // User is logged in, continue request
            chain.doFilter(request, response);

        } catch (UnauthorizedException e) {

            // Redirect unauthorized user to login page
            res.sendRedirect(
                    req.getContextPath() + "/login.jsp");
        }
    }

    @Override
    public void destroy() {
        System.out.println("Authentication Filter Destroyed");
    }
}
