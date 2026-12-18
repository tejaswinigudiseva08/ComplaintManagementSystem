
package com.cms.dao;

import java.sql.SQLException;
import java.util.List;

import com.cms.model.Category;

public interface CategoryDao {

    boolean save(Category category) throws SQLException;

    Category findById(int categoryId) throws SQLException;

    List<Category> findAll() throws SQLException;

    boolean update(Category category) throws SQLException;

    boolean delete(int categoryId) throws SQLException;
}
