
package com.cms.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.cms.model.AnonymousTracking;
import com.cms.service.AnonymousTrackingService;

@WebServlet("/anonymous/track")
public class AnonymousTrackingServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final AnonymousTrackingService trackingService =
            new AnonymousTrackingService();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        request.getRequestDispatcher(
                "/WEB-INF/views/track-complaint.jsp")
                .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String trackingToken =
                request.getParameter("trackingToken");

        if (trackingToken == null ||
                trackingToken.trim().isEmpty()) {

            request.setAttribute(
                    "error", "Please enter your tracking token.");

            doGet(request, response);
            return;
        }

        try {

            AnonymousTracking tracking =
                    trackingService.trackAnonymousComplaint(
                            trackingToken.trim());

            if (tracking == null) {

                request.setAttribute(
                        "error", "Invalid tracking token.");

                doGet(request, response);
                return;
            }

            request.setAttribute("tracking", tracking);

            request.getRequestDispatcher(
                    "/WEB-INF/views/track-complaint.jsp")
                    .forward(request, response);

        } catch (Exception e) {

            e.printStackTrace();

            request.setAttribute(
                    "error", "Unable to track your complaint.");

            doGet(request, response);
        }
    }
}
