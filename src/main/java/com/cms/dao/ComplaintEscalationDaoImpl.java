
package com.cms.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.cms.exceptions.DatabaseException;
import com.cms.model.ComplaintEscalation;
import com.cms.util.DBConnection;

public class ComplaintEscalationDaoImpl implements ComplaintEscalationDao {

    // Save a new escalation
    @Override
    public boolean save(ComplaintEscalation escalation) {

        String sql = "INSERT INTO complaint_escalations "
                   + "(complaint_id, escalated_by, escalated_to, reason, status) "
                   + "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, escalation.getComplaintId());

            if (escalation.getEscalatedBy() == null) {
                ps.setNull(2, java.sql.Types.INTEGER);
            } else {
                ps.setInt(2, escalation.getEscalatedBy());
            }

            if (escalation.getEscalatedTo() == null) {
                ps.setNull(3, java.sql.Types.INTEGER);
            } else {
                ps.setInt(3, escalation.getEscalatedTo());
            }

            ps.setString(4, escalation.getReason());
            ps.setString(5, escalation.getStatus());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new DatabaseException(
                    "Error while saving complaint escalation", e);
        }
    }

    // Find escalations for a complaint
    @Override
    public List<ComplaintEscalation> findByComplaintId(int complaintId) {

        List<ComplaintEscalation> escalations = new ArrayList<>();

        String sql = "SELECT * FROM complaint_escalations "
                   + "WHERE complaint_id = ? "
                   + "ORDER BY escalated_at ASC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, complaintId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    ComplaintEscalation escalation =
                            new ComplaintEscalation();

                    escalation.setEscalationId(
                            rs.getInt("escalation_id"));

                    escalation.setComplaintId(
                            rs.getInt("complaint_id"));

                    int escalatedBy = rs.getInt("escalated_by");

                    if (rs.wasNull()) {
                        escalation.setEscalatedBy(null);
                    } else {
                        escalation.setEscalatedBy(escalatedBy);
                    }

                    int escalatedTo = rs.getInt("escalated_to");

                    if (rs.wasNull()) {
                        escalation.setEscalatedTo(null);
                    } else {
                        escalation.setEscalatedTo(escalatedTo);
                    }

                    escalation.setReason(rs.getString("reason"));
                    escalation.setStatus(rs.getString("status"));

                    Timestamp escalatedAt =
                            rs.getTimestamp("escalated_at");

                    if (escalatedAt != null) {
                        escalation.setEscalatedAt(
                                escalatedAt.toLocalDateTime());
                    }

                    Timestamp resolvedAt =
                            rs.getTimestamp("resolved_at");

                    if (resolvedAt != null) {
                        escalation.setResolvedAt(
                                resolvedAt.toLocalDateTime());
                    }

                    escalations.add(escalation);
                }
            }

        } catch (SQLException e) {
            throw new DatabaseException(
                    "Error while retrieving complaint escalations", e);
        }

        return escalations;
    }

    // Update escalation status
    @Override
    public boolean updateStatus(int escalationId, String status) {

        String sql = "UPDATE complaint_escalations "
                   + "SET status = ?, "
                   + "resolved_at = CASE "
                   + "WHEN ? = 'RESOLVED' THEN CURRENT_TIMESTAMP "
                   + "ELSE resolved_at END "
                   + "WHERE escalation_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setString(2, status);
            ps.setInt(3, escalationId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new DatabaseException(
                    "Error while updating escalation status", e);
        }
    }
}
