package model;

public enum TaskStatus {

    PENDING("pending"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String displayName;

    TaskStatus(String displayName){
        this.displayName=displayName;
    }

    public String getDisplayName () {
        return displayName;
    }
}
