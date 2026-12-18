
package com.cms.dao;

import java.sql.SQLException;
import java.util.List;

import com.cms.model.ComplaintEscalation;

public interface ComplaintEscalationDao {

    // Save a new escalation record
    boolean save(ComplaintEscalation escalation) throws SQLException;

    // Get all escalations for a complaint
    List<ComplaintEscalation> findByComplaintId(int complaintId)
            throws SQLException;

    // Update escalation status
    boolean updateStatus(int escalationId, String status)
            throws SQLException;
}
