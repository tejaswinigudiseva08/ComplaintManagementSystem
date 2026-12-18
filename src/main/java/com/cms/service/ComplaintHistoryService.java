
package com.cms.service;

import java.sql.SQLException;
import java.util.List;

import com.cms.dao.ComplaintHistoryDao;
import com.cms.dao.ComplaintHistoryDaoImpl;
import com.cms.model.ComplaintHistory;

public class ComplaintHistoryService {

    private ComplaintHistoryDao historyDao;

    // Constructor
    public ComplaintHistoryService() {
        this.historyDao = new ComplaintHistoryDaoImpl();
    }

    // Save complaint history
    public boolean addHistory(ComplaintHistory history)
            throws SQLException {

        if (history == null) {
            throw new IllegalArgumentException(
                    "History details are required.");
        }

        if (history.getComplaintId() <= 0) {
            throw new IllegalArgumentException(
                    "Invalid complaint ID.");
        }

        if (history.getNewStatus() == null
                || history.getNewStatus().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "New complaint status is required.");
        }

        return historyDao.save(history);
    }

    // Get complete history of a complaint
    public List<ComplaintHistory> getComplaintHistory(int complaintId)
            throws SQLException {

        if (complaintId <= 0) {
            throw new IllegalArgumentException(
                    "Invalid complaint ID.");
        }

        return historyDao.findByComplaintId(complaintId);
    }
}
