
package com.cms.dao;

import java.sql.SQLException;
import java.util.List;

import com.cms.model.Department;

public interface DepartmentDao {

    boolean save(Department department) throws SQLException;

    Department findById(int departmentId) throws SQLException;

    List<Department> findAll() throws SQLException;

    boolean update(Department department) throws SQLException;

    boolean delete(int departmentId) throws SQLException;
}
