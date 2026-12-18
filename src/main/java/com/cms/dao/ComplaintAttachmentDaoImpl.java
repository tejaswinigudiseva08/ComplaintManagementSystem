
package com.cms.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.cms.exceptions.DatabaseException;
import com.cms.model.ComplaintAttachment;
import com.cms.util.DBConnection;

public class ComplaintAttachmentDaoImpl implements ComplaintAttachmentDao {

    // Save attachment details
    @Override
    public boolean save(ComplaintAttachment attachment) {

        String sql = "INSERT INTO complaint_attachments "
                   + "(complaint_id, file_name, file_path, file_type, file_size) "
                   + "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, attachment.getComplaintId());
            ps.setString(2, attachment.getFileName());
            ps.setString(3, attachment.getFilePath());
            ps.setString(4, attachment.getFileType());
            ps.setLong(5, attachment.getFileSize());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new DatabaseException("Error while saving attachment", e);
        }
    }

    // Find attachments using complaint ID
    @Override
    public List<ComplaintAttachment> findByComplaintId(int complaintId) {

        List<ComplaintAttachment> attachments = new ArrayList<>();

        String sql = "SELECT * FROM complaint_attachments "
                   + "WHERE complaint_id = ? "
                   + "ORDER BY uploaded_at ASC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, complaintId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    ComplaintAttachment attachment =
                            new ComplaintAttachment();

                    attachment.setAttachmentId(
                            rs.getInt("attachment_id"));

                    attachment.setComplaintId(
                            rs.getInt("complaint_id"));

                    attachment.setFileName(
                            rs.getString("file_name"));

                    attachment.setFilePath(
                            rs.getString("file_path"));

                    attachment.setFileType(
                            rs.getString("file_type"));

                    attachment.setFileSize(
                            rs.getLong("file_size"));

                    Timestamp timestamp = rs.getTimestamp("uploaded_at");

                    if (timestamp != null) {
                        attachment.setUploadedAt(
                                timestamp.toLocalDateTime());
                    }

                    attachments.add(attachment);
                }
            }

        } catch (SQLException e) {
            throw new DatabaseException("Error while retrieving attachments", e);
        }

        return attachments;
    }

    // Delete attachment record
    @Override
    public boolean delete(int attachmentId) {

        String sql = "DELETE FROM complaint_attachments "
                   + "WHERE attachment_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, attachmentId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new DatabaseException("Error while deleting attachment", e);
        }
    }
}
