
package com.cms.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;

import com.cms.exceptions.DatabaseException;
import com.cms.model.Feedback;
import com.cms.util.DBConnection;

public class FeedbackDaoImpl implements FeedbackDao {

    // Save user feedback
    @Override
    public boolean save(Feedback feedback) {

        String sql = "INSERT INTO feedback "
                   + "(complaint_id, user_id, rating, comments) "
                   + "VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, feedback.getComplaintId());
            ps.setInt(2, feedback.getUserId());
            ps.setInt(3, feedback.getRating());
            ps.setString(4, feedback.getComments());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new DatabaseException(
                    "Error while saving feedback", e);
        }
    }

    // Find feedback using complaint ID
    @Override
    public Feedback findByComplaintId(int complaintId) {

        String sql = "SELECT * FROM feedback WHERE complaint_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, complaintId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    Feedback feedback = new Feedback();

                    feedback.setFeedbackId(rs.getInt("feedback_id"));
                    feedback.setComplaintId(rs.getInt("complaint_id"));
                    feedback.setUserId(rs.getInt("user_id"));
                    feedback.setRating(rs.getInt("rating"));
                    feedback.setComments(rs.getString("comments"));

                    Timestamp timestamp =
                            rs.getTimestamp("submitted_at");

                    if (timestamp != null) {
                        feedback.setSubmittedAt(
                                timestamp.toLocalDateTime());
                    }

                    return feedback;
                }
            }

        } catch (SQLException e) {
            throw new DatabaseException(
                    "Error while finding feedback", e);
        }

        return null;
    }
}
