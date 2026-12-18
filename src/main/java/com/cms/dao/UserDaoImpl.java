
package com.cms.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.cms.dao.UserDao;
import com.cms.exceptions.DatabaseException;
import com.cms.model.User;
import com.cms.util.DBConnection;

public class UserDaoImpl implements UserDao {

    // Save a new user
    @Override
    public boolean save(User user) {

        String sql = "INSERT INTO users "
                + "(full_name, email, password, phone, role, department_id, is_active) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, user.getFullName());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getPassword());
            ps.setString(4, user.getPhone());
            ps.setString(5, user.getRole());

            if (user.getDepartmentId() == null) {
                ps.setNull(6, java.sql.Types.INTEGER);
            } else {
                ps.setInt(6, user.getDepartmentId());
            }

            ps.setBoolean(7, user.isActive());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new DatabaseException("Error saving user", e);
        }
    }

    // Find user by email
    @Override
    public User findByEmail(String email) {

        String sql = "SELECT * FROM users WHERE email = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return mapUser(rs);
                }
            }

            return null;

        } catch (SQLException e) {
            throw new DatabaseException("Error finding user by email", e);
        }
    }

    // Find user by ID
    @Override
    public User findById(int userId) {

        String sql = "SELECT * FROM users WHERE user_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return mapUser(rs);
                }
            }

            return null;

        } catch (SQLException e) {
            throw new DatabaseException("Error finding user by ID", e);
        }
    }

    // Get all users
    @Override
    public List<User> findAll() {

        List<User> users = new ArrayList<>();

        String sql = "SELECT * FROM users";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                users.add(mapUser(rs));
            }

            return users;

        } catch (SQLException e) {
            throw new DatabaseException("Error retrieving users", e);
        }
    }

    // Update user details
    @Override
    public boolean update(User user) {

        String sql = "UPDATE users SET full_name = ?, "
                + "phone = ?, department_id = ? WHERE user_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, user.getFullName());
            ps.setString(2, user.getPhone());

            if (user.getDepartmentId() == null) {
                ps.setNull(3, java.sql.Types.INTEGER);
            } else {
                ps.setInt(3, user.getDepartmentId());
            }

            ps.setInt(4, user.getUserId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new DatabaseException("Error updating user", e);
        }
    }

    // Convert database record into User object
    private User mapUser(ResultSet rs) throws SQLException {

        User user = new User();

        user.setUserId(rs.getInt("user_id"));
        user.setFullName(rs.getString("full_name"));
        user.setEmail(rs.getString("email"));
        user.setPassword(rs.getString("password"));
        user.setPhone(rs.getString("phone"));
        user.setRole(rs.getString("role"));

        int departmentId = rs.getInt("department_id");

        if (rs.wasNull()) {
            user.setDepartmentId(null);
        } else {
            user.setDepartmentId(departmentId);
        }

        user.setActive(rs.getBoolean("is_active"));

        return user;
    }
}
