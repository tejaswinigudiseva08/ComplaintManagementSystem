
package com.cms.dao;

import java.sql.SQLException;
import java.util.List;

import com.cms.model.ComplaintMessage;

public interface ComplaintMessageDao {

    // Save a new message
    boolean save(ComplaintMessage message) throws SQLException;

    // Get all messages related to a complaint
    List<ComplaintMessage> findByComplaintId(int complaintId)
            throws SQLException;

    // Mark a message as read
    boolean markAsRead(int messageId) throws SQLException;
}
