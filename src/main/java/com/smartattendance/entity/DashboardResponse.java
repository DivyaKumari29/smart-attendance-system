package com.smartattendance.entity;

public class DashboardResponse {

    private long totalStudents;
    private long totalAttendanceRecords;
    private long presentCount;
    private long absentCount;

    public DashboardResponse() {
    }

    public DashboardResponse(long totalStudents,
                             long totalAttendanceRecords,
                             long presentCount,
                             long absentCount) {
        this.totalStudents = totalStudents;
        this.totalAttendanceRecords = totalAttendanceRecords;
        this.presentCount = presentCount;
        this.absentCount = absentCount;
    }

    public long getTotalStudents() {
        return totalStudents;
    }

    public void setTotalStudents(long totalStudents) {
        this.totalStudents = totalStudents;
    }

    public long getTotalAttendanceRecords() {
        return totalAttendanceRecords;
    }

    public void setTotalAttendanceRecords(long totalAttendanceRecords) {
        this.totalAttendanceRecords = totalAttendanceRecords;
    }

    public long getPresentCount() {
        return presentCount;
    }

    public void setPresentCount(long presentCount) {
        this.presentCount = presentCount;
    }

    public long getAbsentCount() {
        return absentCount;
    }

    public void setAbsentCount(long absentCount) {
        this.absentCount = absentCount;
    }
}
