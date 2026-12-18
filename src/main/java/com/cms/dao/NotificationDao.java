
package com.cms.dao;

import java.sql.SQLException;
import java.util.List;

import com.cms.model.Notification;

public interface NotificationDao {

    // Save a new notification
    boolean save(Notification notification) throws SQLException;

    // Get all notifications for a particular user
    List<Notification> findByUserId(int userId) throws SQLException;

    // Mark a notification as read
    boolean markAsRead(int notificationId) throws SQLException;

    // Count unread notifications
    int countUnread(int userId) throws SQLException;
}
