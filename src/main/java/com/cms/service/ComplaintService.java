
package com.cms.service;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import com.cms.dao.ComplaintDao;
import com.cms.dao.ComplaintDaoImpl;
import com.cms.exceptions.ResourceNotFoundException;
import com.cms.model.Complaint;

public class ComplaintService {

    private final ComplaintDao complaintDao;

    public ComplaintService() {
        this.complaintDao = new ComplaintDaoImpl();
    }

    // Submit a new complaint
    public boolean submitComplaint(Complaint complaint) throws SQLException {

        if (complaint == null) {
            throw new IllegalArgumentException("Complaint cannot be null!");
        }

        if (complaint.getSubject() == null ||
            complaint.getSubject().trim().isEmpty()) {
            throw new IllegalArgumentException("Subject is required!");
        }

        if (complaint.getDescription() == null ||
            complaint.getDescription().trim().isEmpty()) {
            throw new IllegalArgumentException("Description is required!");
        }

        if (complaint.getCategoryId() <= 0) {
            throw new IllegalArgumentException("Valid category is required!");
        }

        String trackingId = "CMS-" +
                UUID.randomUUID().toString()
                .substring(0, 8).toUpperCase();

        complaint.setTrackingId(trackingId);
        complaint.setStatus("SUBMITTED");

        LocalDateTime now = LocalDateTime.now();
        complaint.setCreatedAt(now);
        complaint.setUpdatedAt(now);

        return complaintDao.save(complaint);
    }

    // Get complaint by ID
    public Complaint getComplaintById(int complaintId)
            throws SQLException {

        Complaint complaint = complaintDao.findById(complaintId);

        if (complaint == null) {
            throw new ResourceNotFoundException(
                "Complaint not found with ID: " + complaintId
            );
        }

        return complaint;
    }

    // Track complaint using tracking ID
    public Complaint trackComplaint(String trackingId)
            throws SQLException {

        if (trackingId == null || trackingId.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Tracking ID is required!"
            );
        }

        Complaint complaint =
                complaintDao.findByTrackingId(trackingId);

        if (complaint == null) {
            throw new ResourceNotFoundException(
                "Complaint not found with tracking ID: " + trackingId
            );
        }

        return complaint;
    }

    // Get complaints submitted by a particular user
    public List<Complaint> getUserComplaints(int userId)
            throws SQLException {

        if (userId <= 0) {
            throw new IllegalArgumentException("Invalid user ID!");
        }

        return complaintDao.findByUserId(userId);
    }

    // Get all complaints
    public List<Complaint> getAllComplaints()
            throws SQLException {

        return complaintDao.findAll();
    }

    // Update complaint status
    public boolean updateComplaintStatus(int complaintId, String status)
            throws SQLException {

        if (complaintId <= 0) {
            throw new IllegalArgumentException("Invalid complaint ID!");
        }

        if (status == null || status.trim().isEmpty()) {
            throw new IllegalArgumentException("Status is required!");
        }
        String normalizedStatus = status.trim().toUpperCase(java.util.Locale.ROOT);
        if (!java.util.Arrays.asList("SUBMITTED", "IN_PROGRESS", "RESOLVED", "REOPENED", "REJECTED").contains(normalizedStatus)) {
            throw new IllegalArgumentException("Invalid complaint status.");
        }
        getComplaintById(complaintId);
        return complaintDao.updateStatus(complaintId, normalizedStatus);
    }

    // Reopen a resolved complaint
    public boolean reopenComplaint(int complaintId)
            throws SQLException {

        if (complaintId <= 0) {
            throw new IllegalArgumentException("Invalid complaint ID!");
        }

        Complaint complaint = getComplaintById(complaintId);

        if (!"RESOLVED".equalsIgnoreCase(complaint.getStatus())) {
            throw new IllegalArgumentException(
                "Only resolved complaints can be reopened!"
            );
        }

        return complaintDao.reopen(complaintId);
    }

    public boolean assignComplaint(int complaintId, int staffId, int assignedBy) throws SQLException {
        if (complaintId <= 0 || staffId <= 0 || assignedBy <= 0) {
            throw new IllegalArgumentException("Invalid assignment details.");
        }
        getComplaintById(complaintId);
        return complaintDao.assignToStaff(complaintId, staffId, assignedBy);
    }

    // Delete only resolved complaints (Admin-only authorization is enforced by the servlet).
    public boolean deleteResolvedComplaint(int complaintId) throws SQLException {
        if (complaintId <= 0) {
            throw new IllegalArgumentException("Invalid complaint ID!");
        }
        return complaintDao.deleteResolved(complaintId);
    }

    public List<Complaint> getAssignedComplaints(int staffId) throws SQLException {
        if (staffId <= 0) throw new IllegalArgumentException("Invalid staff ID.");
        return complaintDao.findAssignedToStaff(staffId);
    }

    public boolean updateAssignedComplaintStatus(int complaintId, int staffId, String status) throws SQLException {
        if (complaintId <= 0 || staffId <= 0) throw new IllegalArgumentException("Invalid complaint details.");
        String normalized = status == null ? "" : status.trim().toUpperCase(java.util.Locale.ROOT);
        if (!java.util.Arrays.asList("IN_PROGRESS", "RESOLVED").contains(normalized)) {
            throw new IllegalArgumentException("Invalid staff complaint status.");
        }
        return complaintDao.updateAssignedStatus(complaintId, staffId, normalized);
    }
}
