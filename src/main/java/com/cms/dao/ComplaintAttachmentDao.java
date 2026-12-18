
package com.cms.dao;

import java.sql.SQLException;
import java.util.List;

import com.cms.model.ComplaintAttachment;

public interface ComplaintAttachmentDao {

    // Save an uploaded attachment
    boolean save(ComplaintAttachment attachment) throws SQLException;

    // Get all attachments for a particular complaint
    List<ComplaintAttachment> findByComplaintId(int complaintId)
            throws SQLException;

    // Delete an attachment using its ID
    boolean delete(int attachmentId) throws SQLException;
}
