
package com.cms.service;

import java.sql.SQLException;
import java.util.List;

import com.cms.dao.ComplaintAttachmentDao;
import com.cms.dao.ComplaintAttachmentDaoImpl;
import com.cms.model.ComplaintAttachment;

public class ComplaintAttachmentService {

    private ComplaintAttachmentDao attachmentDao;

    public ComplaintAttachmentService() {
        attachmentDao = new ComplaintAttachmentDaoImpl();
    }

    // Save attachment details
    public boolean saveAttachment(ComplaintAttachment attachment)
            throws SQLException {

        if (attachment == null) {
            throw new IllegalArgumentException("Attachment cannot be null");
        }

        if (attachment.getComplaintId() <= 0) {
            throw new IllegalArgumentException("Invalid complaint ID");
        }

        if (attachment.getFileName() == null
                || attachment.getFileName().trim().isEmpty()) {
            throw new IllegalArgumentException("File name is required");
        }

        if (attachment.getFilePath() == null
                || attachment.getFilePath().trim().isEmpty()) {
            throw new IllegalArgumentException("File path is required");
        }

        if (attachment.getFileSize() <= 0) {
            throw new IllegalArgumentException("Invalid file size");
        }

        return attachmentDao.save(attachment);
    }

    // Get all attachments of a complaint
    public List<ComplaintAttachment> getAttachments(int complaintId)
            throws SQLException {

        if (complaintId <= 0) {
            throw new IllegalArgumentException("Invalid complaint ID");
        }

        return attachmentDao.findByComplaintId(complaintId);
    }

    // Delete attachment details
    public boolean deleteAttachment(int attachmentId)
            throws SQLException {

        if (attachmentId <= 0) {
            throw new IllegalArgumentException("Invalid attachment ID");
        }

        return attachmentDao.delete(attachmentId);
    }
}
