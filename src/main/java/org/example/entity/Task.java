package org.example.entity;

public class Task {
    private String project;
    private String description;
    private String assignee;
    private Priority priority;
    private Status status;

    public String getProject() {
        return project;
    }
    public String getDescription() {
        return description;
    }
    public String getAssignee() {
        return assignee;
    }
    public Priority getPriority() {
        return priority;
    }
    public Status getStatus() {
        return status;
    }
    public Task(String project, String description, String assignee, Status status, Priority priority) {
        this.project = project;
        this.description = description;
        this.assignee = assignee;
        this.status = status;
        this.priority = priority;
    }

    @Override
    public boolean equals(Object obje){
        if( this == obje ) return true;
        if( !(obje instanceof Task) ) return false;

        Task other = (Task)obje;
        return this.project.equals(other.project) &&
                this.description.equals(other.description);

    }



}
