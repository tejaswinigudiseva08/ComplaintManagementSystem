
package com.cms.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.cms.exceptions.DatabaseException;
import com.cms.model.Complaint;
import com.cms.util.DBConnection;

public class ComplaintDaoImpl implements ComplaintDao {

    @Override
    public boolean save(Complaint complaint) {

        String sql = "INSERT INTO complaints "
                + "(tracking_id, user_id, category_id, department_id, "
                + "subject, description, status, is_anonymous) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                     sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, complaint.getTrackingId());

            if (complaint.getUserId() == null) {
                ps.setNull(2, java.sql.Types.INTEGER);
            } else {
                ps.setInt(2, complaint.getUserId());
            }

            ps.setInt(3, complaint.getCategoryId());

            if (complaint.getDepartmentId() == null) {
                ps.setNull(4, java.sql.Types.INTEGER);
            } else {
                ps.setInt(4, complaint.getDepartmentId());
            }

            ps.setString(5, complaint.getSubject());
            ps.setString(6, complaint.getDescription());
            ps.setString(7, complaint.getStatus());
            ps.setBoolean(8, complaint.isAnonymous());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                try (ResultSet keys = ps.getGeneratedKeys()) {
                    if (keys.next()) {
                        complaint.setComplaintId(keys.getInt(1));
                    }
                }
                return true;
            }

            return false;

        } catch (SQLException e) {
            throw new DatabaseException("Error while saving complaint", e);
        }
    }

    @Override
    public Complaint findById(int complaintId) {

        String sql = "SELECT * FROM complaints WHERE complaint_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, complaintId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapComplaint(rs);
                }
            }

        } catch (SQLException e) {
            throw new DatabaseException("Error while finding complaint", e);
        }

        return null;
    }

    @Override
    public Complaint findByTrackingId(String trackingId) {

        String sql = "SELECT * FROM complaints WHERE tracking_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, trackingId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapComplaint(rs);
                }
            }

        } catch (SQLException e) {
            throw new DatabaseException("Error while tracking complaint", e);
        }

        return null;
    }

    @Override
    public List<Complaint> findByUserId(int userId) {

        List<Complaint> complaints = new ArrayList<>();

        String sql = "SELECT * FROM complaints WHERE user_id = ? "
                + "ORDER BY created_at DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    complaints.add(mapComplaint(rs));
                }
            }

        } catch (SQLException e) {
            throw new DatabaseException("Error while retrieving user complaints", e);
        }

        return complaints;
    }

    @Override
    public List<Complaint> findAll() {

        List<Complaint> complaints = new ArrayList<>();

        String sql = "SELECT * FROM complaints ORDER BY created_at DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                complaints.add(mapComplaint(rs));
            }

        } catch (SQLException e) {
            throw new DatabaseException("Error while retrieving complaints", e);
        }

        return complaints;
    }

    @Override
    public boolean update(Complaint complaint) {

        String sql = "UPDATE complaints SET subject = ?, "
                + "description = ?, category_id = ?, department_id = ? "
                + "WHERE complaint_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, complaint.getSubject());
            ps.setString(2, complaint.getDescription());
            ps.setInt(3, complaint.getCategoryId());

            if (complaint.getDepartmentId() == null) {
                ps.setNull(4, java.sql.Types.INTEGER);
            } else {
                ps.setInt(4, complaint.getDepartmentId());
            }

            ps.setInt(5, complaint.getComplaintId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new DatabaseException("Error while updating complaint", e);
        }
    }

    @Override
    public boolean updateStatus(int complaintId, String status) {

        String sql = "UPDATE complaints SET status = ?, "
                + "updated_at = CURRENT_TIMESTAMP, "
                + "resolved_at = CASE WHEN ? = 'RESOLVED' THEN CURRENT_TIMESTAMP "
                + "WHEN ? = 'REOPENED' THEN NULL ELSE resolved_at END "
                + "WHERE complaint_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setString(2, status);
            ps.setString(3, status);
            ps.setInt(4, complaintId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new DatabaseException("Error while updating complaint status", e);
        }
    }

    @Override
    public boolean reopen(int complaintId) {

        String sql = "UPDATE complaints SET status = 'REOPENED', "
                + "updated_at = CURRENT_TIMESTAMP, resolved_at = NULL "
                + "WHERE complaint_id = ? AND status = 'RESOLVED'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, complaintId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new DatabaseException("Error while reopening complaint", e);
        }
    }


    @Override
    public boolean assignToStaff(int complaintId, int staffId, int assignedBy) {
        String sql = "INSERT INTO complaint_assignments (complaint_id, staff_id, assigned_by, assigned_at) "
                + "VALUES (?, ?, ?, CURRENT_TIMESTAMP) ON DUPLICATE KEY UPDATE "
                + "staff_id = VALUES(staff_id), assigned_by = VALUES(assigned_by), assigned_at = CURRENT_TIMESTAMP";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, complaintId);
            ps.setInt(2, staffId);
            ps.setInt(3, assignedBy);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new DatabaseException("Error assigning complaint to staff", e);
        }
    }

    @Override
    public List<Complaint> findAssignedToStaff(int staffId) {
        List<Complaint> complaints = new ArrayList<>();
        String sql = "SELECT c.* FROM complaints c JOIN complaint_assignments a "
                + "ON a.complaint_id = c.complaint_id WHERE a.staff_id = ? ORDER BY c.updated_at DESC";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, staffId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) complaints.add(mapComplaint(rs));
            }
            return complaints;
        } catch (SQLException e) {
            throw new DatabaseException("Error retrieving assigned complaints", e);
        }
    }

    @Override
    public boolean updateAssignedStatus(int complaintId, int staffId, String status) {
        String sql = "UPDATE complaints c JOIN complaint_assignments a ON a.complaint_id = c.complaint_id "
                + "SET c.status = ?, c.updated_at = CURRENT_TIMESTAMP, "
                + "c.resolved_at = CASE WHEN ? = 'RESOLVED' THEN CURRENT_TIMESTAMP "
                + "WHEN ? = 'REOPENED' THEN NULL ELSE c.resolved_at END "
                + "WHERE c.complaint_id = ? AND a.staff_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setString(2, status);
            ps.setString(3, status);
            ps.setInt(4, complaintId);
            ps.setInt(5, staffId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new DatabaseException("Error updating assigned complaint status", e);
        }
    }

    @Override
    public boolean deleteResolved(int complaintId) {
        String[] dependentDeletes = {
            "DELETE FROM complaint_messages WHERE complaint_id = ?",
            "DELETE FROM feedback WHERE complaint_id = ?",
            "DELETE FROM complaint_assignments WHERE complaint_id = ?",
            "DELETE FROM notifications WHERE complaint_id = ?",
            "DELETE FROM anonymous_tracking WHERE complaint_id = ?",
            "DELETE FROM complaint_history WHERE complaint_id = ?",
            "DELETE FROM complaint_escalations WHERE complaint_id = ?",
            "DELETE FROM complaint_attachments WHERE complaint_id = ?"
        };
        String deleteComplaint =
                "DELETE FROM complaints WHERE complaint_id = ? AND status = 'RESOLVED'";

        try (Connection con = DBConnection.getConnection()) {
            boolean originalAutoCommit = con.getAutoCommit();
            con.setAutoCommit(false);
            try {
                // Lock and verify the complaint before deleting any related records.
                try (PreparedStatement check = con.prepareStatement(
                        "SELECT complaint_id FROM complaints WHERE complaint_id = ? AND status = 'RESOLVED' FOR UPDATE")) {
                    check.setInt(1, complaintId);
                    try (ResultSet rs = check.executeQuery()) {
                        if (!rs.next()) {
                            con.rollback();
                            return false;
                        }
                    }
                }

                for (String sql : dependentDeletes) {
                    try (PreparedStatement ps = con.prepareStatement(sql)) {
                        ps.setInt(1, complaintId);
                        ps.executeUpdate();
                    }
                }

                int deleted;
                try (PreparedStatement ps = con.prepareStatement(deleteComplaint)) {
                    ps.setInt(1, complaintId);
                    deleted = ps.executeUpdate();
                }
                if (deleted != 1) {
                    con.rollback();
                    return false;
                }
                con.commit();
                return true;
            } catch (SQLException e) {
                con.rollback();
                throw e;
            } finally {
                try { con.setAutoCommit(originalAutoCommit); } catch (SQLException ignored) { }
            }
        } catch (SQLException e) {
            throw new DatabaseException("Error while deleting resolved complaint", e);
        }
    }

    private Complaint mapComplaint(ResultSet rs) throws SQLException {

        Complaint complaint = new Complaint();

        complaint.setComplaintId(rs.getInt("complaint_id"));
        complaint.setTrackingId(rs.getString("tracking_id"));

        int userId = rs.getInt("user_id");
        complaint.setUserId(rs.wasNull() ? null : userId);

        complaint.setCategoryId(rs.getInt("category_id"));

        int departmentId = rs.getInt("department_id");
        complaint.setDepartmentId(rs.wasNull() ? null : departmentId);

        complaint.setSubject(rs.getString("subject"));
        complaint.setDescription(rs.getString("description"));
        complaint.setStatus(rs.getString("status"));
        complaint.setAnonymous(rs.getBoolean("is_anonymous"));

        Timestamp created = rs.getTimestamp("created_at");
        if (created != null) {
            complaint.setCreatedAt(created.toLocalDateTime());
        }

        Timestamp updated = rs.getTimestamp("updated_at");
        if (updated != null) {
            complaint.setUpdatedAt(updated.toLocalDateTime());
        }

        Timestamp deadline = rs.getTimestamp("sla_deadline");
        if (deadline != null) {
            complaint.setSlaDeadline(deadline.toLocalDateTime());
        }

        Timestamp resolved = rs.getTimestamp("resolved_at");
        if (resolved != null) {
            complaint.setResolvedAt(resolved.toLocalDateTime());
        }

        return complaint;
    }
}
