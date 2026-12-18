
package com.cms.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.cms.exceptions.DatabaseException;
import com.cms.model.ComplaintHistory;
import com.cms.util.DBConnection;

public class ComplaintHistoryDaoImpl implements ComplaintHistoryDao {

    // Save complaint history
    @Override
    public boolean save(ComplaintHistory history) {

        String sql = "INSERT INTO complaint_history "
                   + "(complaint_id, changed_by, old_status, new_status, remarks) "
                   + "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, history.getComplaintId());

            if (history.getChangedBy() == null) {
                ps.setNull(2, java.sql.Types.INTEGER);
            } else {
                ps.setInt(2, history.getChangedBy());
            }

            ps.setString(3, history.getOldStatus());
            ps.setString(4, history.getNewStatus());
            ps.setString(5, history.getRemarks());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new DatabaseException("Error while saving complaint history", e);
        }
    }

    // Find history using complaint ID
    @Override
    public List<ComplaintHistory> findByComplaintId(int complaintId) {

        List<ComplaintHistory> historyList = new ArrayList<>();

        String sql = "SELECT * FROM complaint_history "
                   + "WHERE complaint_id = ? "
                   + "ORDER BY changed_at ASC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, complaintId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    ComplaintHistory history = new ComplaintHistory();

                    history.setHistoryId(rs.getInt("history_id"));
                    history.setComplaintId(rs.getInt("complaint_id"));

                    int changedBy = rs.getInt("changed_by");

                    if (rs.wasNull()) {
                        history.setChangedBy(null);
                    } else {
                        history.setChangedBy(changedBy);
                    }

                    history.setOldStatus(rs.getString("old_status"));
                    history.setNewStatus(rs.getString("new_status"));
                    history.setRemarks(rs.getString("remarks"));

                    Timestamp timestamp = rs.getTimestamp("changed_at");

                    if (timestamp != null) {
                        history.setChangedAt(timestamp.toLocalDateTime());
                    }

                    historyList.add(history);
                }
            }

        } catch (SQLException e) {
            throw new DatabaseException("Error while retrieving complaint history", e);
        }

        return historyList;
    }
}
