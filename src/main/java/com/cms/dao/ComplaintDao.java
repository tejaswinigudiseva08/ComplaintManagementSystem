
package com.cms.dao;

import java.sql.SQLException;
import java.util.List;

import com.cms.model.Complaint;

public interface ComplaintDao {

    boolean save(Complaint complaint) throws SQLException;

    Complaint findById(int complaintId) throws SQLException;

    Complaint findByTrackingId(String trackingId) throws SQLException;

    List<Complaint> findByUserId(int userId) throws SQLException;

    List<Complaint> findAll() throws SQLException;

    boolean update(Complaint complaint) throws SQLException;

    boolean updateStatus(int complaintId, String status) throws SQLException;

    boolean reopen(int complaintId) throws SQLException;

    boolean assignToStaff(int complaintId, int staffId, int assignedBy) throws SQLException;

    List<Complaint> findAssignedToStaff(int staffId) throws SQLException;

    boolean updateAssignedStatus(int complaintId, int staffId, String status) throws SQLException;

    boolean deleteResolved(int complaintId) throws SQLException;
}
