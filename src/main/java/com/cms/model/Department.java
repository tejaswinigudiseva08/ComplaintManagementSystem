package com.cms.model;

import java.time.LocalDateTime;

public class Department {

    private int departmentId;
    private String departmentName;
    private String description;
    private boolean active;
    private LocalDateTime createdAt;

    public Department() {
    }

    public Department(int departmentId, String departmentName,
                      String description) {

        this.departmentId = departmentId;
        this.departmentName = departmentName;
        this.description = description;
    }

    

    public int getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(int departmentId) {
        this.departmentId = departmentId;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
