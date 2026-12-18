
package com.cms.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.cms.exceptions.DatabaseException;
import com.cms.model.Department;
import com.cms.util.DBConnection;

public class DepartmentDaoImpl implements DepartmentDao {

    @Override
    public boolean save(Department department) {

        String sql = "INSERT INTO departments "
                   + "(department_name, description) VALUES (?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, department.getDepartmentName());
            ps.setString(2, department.getDescription());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new DatabaseException("Error while saving department", e);
        }
    }

    @Override
    public Department findById(int departmentId) {

        String sql = "SELECT * FROM departments WHERE department_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, departmentId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return mapDepartment(rs);
                }
            }

        } catch (SQLException e) {
            throw new DatabaseException("Error while finding department", e);
        }

        return null;
    }

    @Override
    public List<Department> findAll() {

        List<Department> departments = new ArrayList<>();

        String sql = "SELECT * FROM departments";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                departments.add(mapDepartment(rs));
            }

        } catch (SQLException e) {
            throw new DatabaseException("Error while retrieving departments", e);
        }

        return departments;
    }

    @Override
    public boolean update(Department department) {

        String sql = "UPDATE departments SET department_name = ?, "
                   + "description = ? WHERE department_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, department.getDepartmentName());
            ps.setString(2, department.getDescription());
            ps.setInt(3, department.getDepartmentId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new DatabaseException("Error while updating department", e);
        }
    }

    @Override
    public boolean delete(int departmentId) {

        String sql = "DELETE FROM departments WHERE department_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, departmentId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new DatabaseException("Error while deleting department", e);
        }
    }

    private Department mapDepartment(ResultSet rs) throws SQLException {

        Department department = new Department();

        department.setDepartmentId(rs.getInt("department_id"));
        department.setDepartmentName(rs.getString("department_name"));
        department.setDescription(rs.getString("description"));
        department.setActive(rs.getBoolean("is_active"));

        return department;
    }
}
