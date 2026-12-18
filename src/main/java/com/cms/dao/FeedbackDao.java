
package com.cms.dao;

import java.sql.SQLException;
import com.cms.model.Feedback;

public interface FeedbackDao {

    // Save user feedback
    boolean save(Feedback feedback) throws SQLException;

    // Find feedback for a particular complaint
    Feedback findByComplaintId(int complaintId) throws SQLException;
}
