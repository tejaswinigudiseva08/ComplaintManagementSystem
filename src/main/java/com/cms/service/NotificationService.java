
package com.cms.service;

import java.sql.SQLException;
import java.util.List;

import com.cms.dao.NotificationDao;
import com.cms.dao.NotificationDaoImpl;
import com.cms.model.Notification;

public class NotificationService {

    private NotificationDao notificationDao;

    public NotificationService() {
        notificationDao = new NotificationDaoImpl();
    }

    // Create a notification
    public boolean createNotification(Notification notification)
            throws SQLException {

        if (notification == null) {
            throw new IllegalArgumentException("Notification cannot be null");
        }

        if (notification.getUserId() <= 0) {
            throw new IllegalArgumentException("Invalid user ID");
        }

        if (notification.getTitle() == null
                || notification.getTitle().trim().isEmpty()) {
            throw new IllegalArgumentException("Notification title is required");
        }

        if (notification.getMessage() == null
                || notification.getMessage().trim().isEmpty()) {
            throw new IllegalArgumentException("Notification message is required");
        }

        return notificationDao.save(notification);
    }

    // Get notifications for a user
    public List<Notification> getUserNotifications(int userId)
            throws SQLException {

        if (userId <= 0) {
            throw new IllegalArgumentException("Invalid user ID");
        }

        return notificationDao.findByUserId(userId);
    }

    // Mark notification as read
    public boolean markAsRead(int notificationId)
            throws SQLException {

        if (notificationId <= 0) {
            throw new IllegalArgumentException("Invalid notification ID");
        }

        return notificationDao.markAsRead(notificationId);
    }

    // Count unread notifications
    public int getUnreadCount(int userId) throws SQLException {

        if (userId <= 0) {
            throw new IllegalArgumentException("Invalid user ID");
        }

        return notificationDao.countUnread(userId);
    }
}
