
package com.cms.dao;

import java.sql.SQLException;
import java.util.List;

import com.cms.model.User;

public interface UserDao {

    boolean save(User user) throws SQLException;

    User findByEmail(String email) throws SQLException;

    User findById(int userId) throws SQLException;

    List<User> findAll() throws SQLException;

    boolean update(User user) throws SQLException;
}
