
package com.cms.model;

import java.time.LocalDateTime;

public class ComplaintEscalation {

    private int escalationId;
    private int complaintId;
    private Integer escalatedBy;
    private Integer escalatedTo;
    private String reason;
    private String status;
    private LocalDateTime escalatedAt;
    private LocalDateTime resolvedAt;

    public ComplaintEscalation() {
    }

    public int getEscalationId() {
        return escalationId;
    }

    public void setEscalationId(int escalationId) {
        this.escalationId = escalationId;
    }

    public int getComplaintId() {
        return complaintId;
    }

    public void setComplaintId(int complaintId) {
        this.complaintId = complaintId;
    }

    public Integer getEscalatedBy() {
        return escalatedBy;
    }

    public void setEscalatedBy(Integer escalatedBy) {
        this.escalatedBy = escalatedBy;
    }

    public Integer getEscalatedTo() {
        return escalatedTo;
    }

    public void setEscalatedTo(Integer escalatedTo) {
        this.escalatedTo = escalatedTo;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getEscalatedAt() {
        return escalatedAt;
    }

    public void setEscalatedAt(LocalDateTime escalatedAt) {
        this.escalatedAt = escalatedAt;
    }

    public LocalDateTime getResolvedAt() {
        return resolvedAt;
    }

    public void setResolvedAt(LocalDateTime resolvedAt) {
        this.resolvedAt = resolvedAt;
    }
}
