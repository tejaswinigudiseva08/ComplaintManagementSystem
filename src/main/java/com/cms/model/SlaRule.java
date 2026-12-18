
package com.cms.model;

import java.time.LocalDateTime;

public class SlaRule {

    private int slaRuleId;
    private int categoryId;
    private int resolutionHours;
    private boolean active;
    private LocalDateTime createdAt;

    public SlaRule() {
    }

    public int getSlaRuleId() {
        return slaRuleId;
    }

    public void setSlaRuleId(int slaRuleId) {
        this.slaRuleId = slaRuleId;
    }

    public int getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }

    public int getResolutionHours() {
        return resolutionHours;
    }

    public void setResolutionHours(int resolutionHours) {
        this.resolutionHours = resolutionHours;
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
