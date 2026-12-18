
package com.cms.service;

import java.sql.SQLException;
import java.util.List;

import com.cms.dao.DepartmentDao;
import com.cms.dao.DepartmentDaoImpl;
import com.cms.model.Department;

public class DepartmentService {

    private DepartmentDao departmentDao;

    // Constructor
    public DepartmentService() {
        this.departmentDao = new DepartmentDaoImpl();
    }

    // Add a new department
    public boolean addDepartment(Department department)
            throws SQLException {

        if (department == null) {
            throw new IllegalArgumentException(
                    "Department details are required.");
        }

        if (department.getDepartmentName() == null
                || department.getDepartmentName().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Department name is required.");
        }

        return departmentDao.save(department);
    }

    // Get department by ID
    public Department getDepartmentById(int departmentId)
            throws SQLException {

        if (departmentId <= 0) {
            return null;
        }

        return departmentDao.findById(departmentId);
    }

    // Get all departments
    public List<Department> getAllDepartments() throws SQLException {

        return departmentDao.findAll();
    }

    // Update department
    public boolean updateDepartment(Department department)
            throws SQLException {

        if (department == null || department.getDepartmentId() <= 0) {
            throw new IllegalArgumentException(
                    "Valid department details are required.");
        }

        if (department.getDepartmentName() == null
                || department.getDepartmentName().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Department name is required.");
        }

        return departmentDao.update(department);
    }

    // Delete department
    public boolean deleteDepartment(int departmentId)
            throws SQLException {

        if (departmentId <= 0) {
            throw new IllegalArgumentException(
                    "Invalid department ID.");
        }

        return departmentDao.delete(departmentId);
    }
}
