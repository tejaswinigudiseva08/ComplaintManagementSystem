
package com.cms.service;

import java.sql.SQLException;
import java.util.List;

import com.cms.dao.ComplaintEscalationDao;
import com.cms.dao.ComplaintEscalationDaoImpl;
import com.cms.model.ComplaintEscalation;

public class ComplaintEscalationService {

    private ComplaintEscalationDao escalationDao;

    public ComplaintEscalationService() {
        escalationDao = new ComplaintEscalationDaoImpl();
    }

    // Escalate a complaint
    public boolean escalateComplaint(ComplaintEscalation escalation)
            throws SQLException {

        if (escalation == null) {
            throw new IllegalArgumentException("Escalation cannot be null");
        }

        if (escalation.getComplaintId() <= 0) {
            throw new IllegalArgumentException("Invalid complaint ID");
        }

        if (escalation.getReason() == null
                || escalation.getReason().trim().isEmpty()) {
            throw new IllegalArgumentException("Escalation reason is required");
        }

        if (escalation.getEscalatedTo() == null
                || escalation.getEscalatedTo() <= 0) {
            throw new IllegalArgumentException("Invalid escalation recipient");
        }

        escalation.setStatus("OPEN");

        return escalationDao.save(escalation);
    }

    // Get escalation history for a complaint
    public List<ComplaintEscalation> getEscalations(int complaintId)
            throws SQLException {

        if (complaintId <= 0) {
            throw new IllegalArgumentException("Invalid complaint ID");
        }

        return escalationDao.findByComplaintId(complaintId);
    }

    // Update escalation status
    public boolean updateEscalationStatus(int escalationId, String status)
            throws SQLException {

        if (escalationId <= 0) {
            throw new IllegalArgumentException("Invalid escalation ID");
        }

        if (status == null
                || (!status.equals("OPEN")
                && !status.equals("IN_PROGRESS")
                && !status.equals("RESOLVED"))) {
            throw new IllegalArgumentException("Invalid escalation status");
        }

        return escalationDao.updateStatus(escalationId, status);
    }
}
