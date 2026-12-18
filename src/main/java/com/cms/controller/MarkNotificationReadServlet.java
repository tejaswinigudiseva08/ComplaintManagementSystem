
package com.cms.controller;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.cms.model.User;
import com.cms.service.NotificationService;

@WebServlet("/notification/mark-read")
public class MarkNotificationReadServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final NotificationService notificationService =
            new NotificationService();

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

        try {

            int notificationId = Integer.parseInt(
                    request.getParameter("notificationId"));

            if (notificationId <= 0) {

                response.sendError(
                        HttpServletResponse.SC_BAD_REQUEST,
                        "Invalid notification ID");
                return;
            }

            boolean updated =
                    notificationService.markAsRead(notificationId);

            if (updated) {

                response.sendRedirect(
                        request.getContextPath() + "/notifications");

            } else {

                response.sendError(
                        HttpServletResponse.SC_NOT_FOUND,
                        "Notification could not be updated");
            }

        } catch (NumberFormatException e) {

            response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Invalid notification ID");

        } catch (SQLException e) {

            e.printStackTrace();

            response.sendError(
                    HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                    "Database error while updating notification");
        }
    }
}
