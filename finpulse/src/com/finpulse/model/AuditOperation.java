package com.finpulse.model;

public class AuditOperation {
    private String id;
    private int startTime;
    private int endTime;
    private String auditor;

    public AuditOperation(String id, int startTime, int endTime, String auditor) {
        this.id = id;
        this.startTime = startTime;
        this.endTime = endTime;
        this.auditor = auditor;
    }

    public String getId() {
        return id;
    }

    public int getStartTime() {
        return startTime;
    }

    public int getEndTime() {
        return endTime;
    }

    public String getAuditor() {
        return auditor;
    }

    @Override
    public String toString() {
        return String.format("Audit[ID: %s, Time: [%d - %d], Auditor: %s]",
                id, startTime, endTime, auditor);
    }
}
