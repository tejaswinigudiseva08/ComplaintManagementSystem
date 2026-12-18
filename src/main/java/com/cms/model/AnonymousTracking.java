package com.cms.model;
import java.time.LocalDateTime;

public class AnonymousTracking {

    private int trackingRecordId;
    private int complaintId;
    private String trackingToken;
    private String email;
    private LocalDateTime createdAt;

    public AnonymousTracking() {
    }

    public int getTrackingRecordId() {
        return trackingRecordId;
    }

    public void setTrackingRecordId(int trackingRecordId) {
        this.trackingRecordId = trackingRecordId;
    }

    public int getComplaintId() {
        return complaintId;
    }

    public void setComplaintId(int complaintId) {
        this.complaintId = complaintId;
    }

    public String getTrackingToken() {
        return trackingToken;
    }

    public void setTrackingToken(String trackingToken) {
        this.trackingToken = trackingToken;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}



