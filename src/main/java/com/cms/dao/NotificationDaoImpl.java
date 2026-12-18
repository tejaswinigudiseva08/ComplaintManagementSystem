
package com.cms.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.cms.exceptions.DatabaseException;
import com.cms.model.Notification;
import com.cms.util.DBConnection;

public class NotificationDaoImpl implements NotificationDao {

    // Save a new notification
    @Override
    public boolean save(Notification notification) {

        String sql = "INSERT INTO notifications "
                   + "(user_id, complaint_id, title, message) "
                   + "VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, notification.getUserId());

            if (notification.getComplaintId() == null) {
                ps.setNull(2, java.sql.Types.INTEGER);
            } else {
                ps.setInt(2, notification.getComplaintId());
            }

            ps.setString(3, notification.getTitle());
            ps.setString(4, notification.getMessage());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new DatabaseException(
                    "Error while saving notification", e);
        }
    }

    // Find notifications for a user
    @Override
    public List<Notification> findByUserId(int userId) {

        List<Notification> notifications = new ArrayList<>();

        String sql = "SELECT * FROM notifications "
                   + "WHERE user_id = ? "
                   + "ORDER BY created_at DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Notification notification = new Notification();

                    notification.setNotificationId(
                            rs.getInt("notification_id"));

                    notification.setUserId(
                            rs.getInt("user_id"));

                    int complaintId = rs.getInt("complaint_id");

                    if (rs.wasNull()) {
                        notification.setComplaintId(null);
                    } else {
                        notification.setComplaintId(complaintId);
                    }

                    notification.setTitle(rs.getString("title"));
                    notification.setMessage(rs.getString("message"));
                    notification.setRead(rs.getBoolean("is_read"));

                    Timestamp timestamp = rs.getTimestamp("created_at");

                    if (timestamp != null) {
                        notification.setCreatedAt(
                                timestamp.toLocalDateTime());
                    }

                    notifications.add(notification);
                }
            }

        } catch (SQLException e) {
            throw new DatabaseException(
                    "Error while retrieving notifications", e);
        }

        return notifications;
    }

    // Mark notification as read
    @Override
    public boolean markAsRead(int notificationId) {

        String sql = "UPDATE notifications "
                   + "SET is_read = TRUE "
                   + "WHERE notification_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, notificationId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new DatabaseException(
                    "Error while marking notification as read", e);
        }
    }

    // Count unread notifications
    @Override
    public int countUnread(int userId) {

        String sql = "SELECT COUNT(*) FROM notifications "
                   + "WHERE user_id = ? AND is_read = FALSE";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }

        } catch (SQLException e) {
            throw new DatabaseException(
                    "Error while counting unread notifications", e);
        }

        return 0;
    }
}
