package model;

public class Task {
    private int taskID;
    private String taskName;
    private String description;
    private int assignedBy;
    private int assignedTo;
    private Priority priority ;
    private long createdTime;
    private long dueDate;
    private long completedTime;
    private TaskStatus status;

    public int getTaskID () {
        return taskID;
    }

    public void setTaskID (int taskID) {
        this.taskID = taskID;
    }

    public String getTaskName () {
        return taskName;
    }

    public void setTaskName (String taskName) {
        this.taskName = taskName;
    }

    public String getDescription () {
        return description;
    }

    public void setDescription (String description) {
        this.description = description;
    }

    public int getAssignedBy () {
        return assignedBy;
    }

    public void setAssignedBy (int assignedBy) {
        this.assignedBy = assignedBy;
    }

    public int getAssignedTo () {
        return assignedTo;
    }

    public void setAssignedTo (int assignedTo) {
        this.assignedTo = assignedTo;
    }

    public long getDueDate () {
        return dueDate;
    }

    public void setDueDate (long dueDate) {
        this.dueDate = dueDate;
    }

    public long getCompletedTime () {
        return completedTime;
    }

    public void setCompletedTime (long completedTime) {
        this.completedTime = completedTime;
    }

    public TaskStatus getStatus () {
        return status;
    }

    public void setStatus (TaskStatus status) {
        this.status = status;
    }

    public Priority getPriority () {
        return priority;
    }

    public void setPriority (Priority priority) {
        this.priority = priority;
    }

    public long getCreatedTime () {
        return createdTime;
    }

    public void setCreatedTime (long createdTime) {
        this.createdTime = createdTime;
    }
}
