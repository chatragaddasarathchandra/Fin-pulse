package com.finpulse.model;

public class SettlementTask {
    private String taskId;
    private String description;
    private int estimatedDurationMinutes;

    public SettlementTask(String taskId, String description, int estimatedDurationMinutes) {
        this.taskId = taskId;
        this.description = description;
        this.estimatedDurationMinutes = estimatedDurationMinutes;
    }

    public String getTaskId() {
        return taskId;
    }

    public String getDescription() {
        return description;
    }

    public int getEstimatedDurationMinutes() {
        return estimatedDurationMinutes;
    }

    @Override
    public String toString() {
        return String.format("SettlementTask[ID: %s, Desc: '%s', Duration: %d mins]",
                taskId, description, estimatedDurationMinutes);
    }
}
