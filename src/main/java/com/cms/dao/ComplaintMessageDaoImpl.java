
package com.cms.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.cms.exceptions.DatabaseException;
import com.cms.model.ComplaintMessage;
import com.cms.util.DBConnection;

public class ComplaintMessageDaoImpl implements ComplaintMessageDao {

    // Save a new message
    @Override
    public boolean save(ComplaintMessage message) {

        String sql = "INSERT INTO complaint_messages "
                   + "(complaint_id, sender_id, receiver_id, message_text) "
                   + "VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, message.getComplaintId());
            ps.setInt(2, message.getSenderId());
            ps.setInt(3, message.getReceiverId());
            ps.setString(4, message.getMessage());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new DatabaseException("Error while saving message", e);
        }
    }

    // Get all messages for a complaint
    @Override
    public List<ComplaintMessage> findByComplaintId(int complaintId) {

        List<ComplaintMessage> messages = new ArrayList<>();

        String sql = "SELECT * FROM complaint_messages "
                   + "WHERE complaint_id = ? "
                   + "ORDER BY sent_at ASC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, complaintId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    ComplaintMessage message = new ComplaintMessage();

                    message.setMessageId(rs.getInt("message_id"));
                    message.setComplaintId(rs.getInt("complaint_id"));
                    message.setSenderId(rs.getInt("sender_id"));
                    message.setReceiverId(rs.getInt("receiver_id"));
                    message.setMessage(rs.getString("message_text"));
                    message.setRead(rs.getBoolean("is_read"));

                    Timestamp timestamp = rs.getTimestamp("sent_at");

                    if (timestamp != null) {
                        message.setSentAt(timestamp.toLocalDateTime());
                    }

                    messages.add(message);
                }
            }

        } catch (SQLException e) {
            throw new DatabaseException("Error while retrieving messages", e);
        }

        return messages;
    }

    // Mark a message as read
    @Override
    public boolean markAsRead(int messageId) {

        String sql = "UPDATE complaint_messages "
                   + "SET is_read = TRUE "
                   + "WHERE message_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, messageId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new DatabaseException("Error while marking message as read", e);
        }
    }
}
