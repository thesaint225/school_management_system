package com.miessan.schoolmanagement.student.entity;

import jakarta.persistence.Embeddable;

@Embeddable
public class DailyAttendance {

    private String status;
    private String timestamp;

    public DailyAttendance() {
    }

    public DailyAttendance(String status, String timestamp) {
        this.status = status;
        this.timestamp = timestamp;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }
}
