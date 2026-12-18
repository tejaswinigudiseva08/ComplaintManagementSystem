
package com.cms.service;

import java.sql.SQLException;
import java.util.List;

import com.cms.dao.ComplaintMessageDao;
import com.cms.dao.ComplaintMessageDaoImpl;
import com.cms.model.ComplaintMessage;

public class ComplaintMessageService {

    private ComplaintMessageDao messageDao;

    public ComplaintMessageService() {
        messageDao = new ComplaintMessageDaoImpl();
    }

    // Send a message
    public boolean sendMessage(ComplaintMessage message)
            throws SQLException {

        if (message == null) {
            throw new IllegalArgumentException("Message cannot be null");
        }

        if (message.getComplaintId() <= 0) {
            throw new IllegalArgumentException("Invalid complaint ID");
        }

        if (message.getSenderId() <= 0) {
            throw new IllegalArgumentException("Invalid sender ID");
        }

        if (message.getReceiverId() <= 0) {
            throw new IllegalArgumentException("Invalid receiver ID");
        }

        if (message.getMessage() == null
                || message.getMessage().trim().isEmpty()) {
            throw new IllegalArgumentException("Message cannot be empty");
        }

        return messageDao.save(message);
    }

    // Get all messages for a complaint
    public List<ComplaintMessage> getMessages(int complaintId)
            throws SQLException {

        if (complaintId <= 0) {
            throw new IllegalArgumentException("Invalid complaint ID");
        }

        return messageDao.findByComplaintId(complaintId);
    }

    // Mark a message as read
    public boolean markMessageAsRead(int messageId)
            throws SQLException {

        if (messageId <= 0) {
            throw new IllegalArgumentException("Invalid message ID");
        }

        return messageDao.markAsRead(messageId);
    }
}
