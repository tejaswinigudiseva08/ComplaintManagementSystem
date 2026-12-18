
package com.cms.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.cms.model.Notification;
import com.cms.model.User;
import com.cms.service.NotificationService;

@WebServlet("/notifications")
public class NotificationServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private NotificationService notificationService;

    @Override
    public void init() throws ServletException {
        notificationService = new NotificationService();
    }

    @Override
    protected void doGet(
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

            List<Notification> notifications =
                    notificationService.getUserNotifications(
                            user.getUserId());

            int unreadCount =
                    notificationService.getUnreadCount(
                            user.getUserId());

            request.setAttribute("notifications", notifications);
            request.setAttribute("unreadCount", unreadCount);

            request.getRequestDispatcher(
                    "/WEB-INF/views/notifications.jsp")
                    .forward(request, response);

        } catch (Exception e) {

            e.printStackTrace();

            request.setAttribute("error",
                    "Unable to load notifications.");

            request.getRequestDispatcher(
                    "/WEB-INF/views/error.jsp")
                    .forward(request, response);
        }
    }
}
