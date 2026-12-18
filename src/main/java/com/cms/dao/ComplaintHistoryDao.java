
package com.cms.dao;

import java.sql.SQLException;
import java.util.List;

import com.cms.model.ComplaintHistory;

public interface ComplaintHistoryDao {

    // Save a complaint status change in history
    boolean save(ComplaintHistory history) throws SQLException;

    // Get complete history of a particular complaint
    List<ComplaintHistory> findByComplaintId(int complaintId) throws SQLException;
}
