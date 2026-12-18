
package com.cms.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;

import com.cms.exceptions.DatabaseException;
import com.cms.model.AnonymousTracking;
import com.cms.util.DBConnection;

public class AnonymousTrackingDaoImpl implements AnonymousTrackingDao {

    // Save anonymous tracking details
    @Override
    public boolean save(AnonymousTracking tracking) {

        String sql = "INSERT INTO anonymous_tracking "
                   + "(complaint_id, tracking_token, email) "
                   + "VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, tracking.getComplaintId());
            ps.setString(2, tracking.getTrackingToken());
            ps.setString(3, tracking.getEmail());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new DatabaseException(
                    "Error while saving anonymous tracking details", e);
        }
    }

    // Find anonymous complaint using tracking token
    @Override
    public AnonymousTracking findByToken(String trackingToken) {

        String sql = "SELECT * FROM anonymous_tracking "
                   + "WHERE tracking_token = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, trackingToken);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    AnonymousTracking tracking =
                            new AnonymousTracking();

                    tracking.setTrackingRecordId(
                            rs.getInt("tracking_record_id"));

                    tracking.setComplaintId(
                            rs.getInt("complaint_id"));

                    tracking.setTrackingToken(
                            rs.getString("tracking_token"));

                    tracking.setEmail(
                            rs.getString("email"));

                    Timestamp timestamp =
                            rs.getTimestamp("created_at");

                    if (timestamp != null) {
                        tracking.setCreatedAt(
                                timestamp.toLocalDateTime());
                    }

                    return tracking;
                }
            }

        } catch (SQLException e) {
            throw new DatabaseException(
                    "Error while finding anonymous tracking details", e);
        }

        return null;
    }
}
