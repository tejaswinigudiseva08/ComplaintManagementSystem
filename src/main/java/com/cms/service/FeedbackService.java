package com.cms.service;

import java.sql.SQLException;

import com.cms.dao.FeedbackDao;
import com.cms.dao.FeedbackDaoImpl;
import com.cms.model.Feedback;

public class FeedbackService {

    private FeedbackDao feedbackDao;

    public FeedbackService() {
        feedbackDao = new FeedbackDaoImpl();
    }

    // Submit feedback
    public boolean submitFeedback(Feedback feedback)
            throws SQLException {

        if (feedback == null) {
            throw new IllegalArgumentException("Feedback cannot be null");
        }

        if (feedback.getComplaintId() <= 0) {
            throw new IllegalArgumentException("Invalid complaint ID");
        }

        if (feedback.getUserId() <= 0) {
            throw new IllegalArgumentException("Invalid user ID");
        }

        if (feedback.getRating() < 1 || feedback.getRating() > 5) {
            throw new IllegalArgumentException(
                    "Rating must be between 1 and 5");
        }

        return feedbackDao.save(feedback);
    }

    // Get feedback for a complaint
    public Feedback getFeedbackByComplaintId(int complaintId)
            throws SQLException {

        if (complaintId <= 0) {
            throw new IllegalArgumentException("Invalid complaint ID");
        }

        return feedbackDao.findByComplaintId(complaintId);
    }
}
