
package com.cms.service;

import java.sql.SQLException;
import java.util.List;

import com.cms.dao.CategoryDao;
import com.cms.dao.CategoryDaoImpl;
import com.cms.model.Category;

public class CategoryService {

    private CategoryDao categoryDao;

    // Constructor
    public CategoryService() {
        this.categoryDao = new CategoryDaoImpl();
    }

    // Add a new category
    public boolean addCategory(Category category) throws SQLException {

        if (category == null) {
            throw new IllegalArgumentException(
                    "Category details are required.");
        }

        if (category.getCategoryName() == null
                || category.getCategoryName().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Category name is required.");
        }

        return categoryDao.save(category);
    }

    // Get category by ID
    public Category getCategoryById(int categoryId) throws SQLException {

        if (categoryId <= 0) {
            return null;
        }

        return categoryDao.findById(categoryId);
    }

    // Get all categories
    public List<Category> getAllCategories() throws SQLException {

        return categoryDao.findAll();
    }

    // Update category
    public boolean updateCategory(Category category) throws SQLException {

        if (category == null || category.getCategoryId() <= 0) {
            throw new IllegalArgumentException(
                    "Valid category details are required.");
        }

        if (category.getCategoryName() == null
                || category.getCategoryName().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Category name is required.");
        }

        return categoryDao.update(category);
    }

    // Delete category
    public boolean deleteCategory(int categoryId) throws SQLException {

        if (categoryId <= 0) {
            throw new IllegalArgumentException(
                    "Invalid category ID.");
        }

        return categoryDao.delete(categoryId);
    }
}
