package com.taskline.taskline.entity;

import com.taskline.taskline.enums.Priority;
import com.taskline.taskline.enums.Status;
import jakarta.persistence.*;

@Entity
@Table(name = "tasks")
public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long taskId;
    private String title;
    private String description;
    private String manager;

    @Enumerated(EnumType.STRING)
    private Status status;

    @Enumerated(EnumType.STRING)
    private Priority priority;

    @ManyToOne
    @JoinColumn(name = "project_id")
    private Project project;

    public Task() {}

    public Long getTaskId(){ return taskId; }
    public void setTaskId(Long taskId){ this.taskId = taskId; }
    public String getTitle() { return title; }
    public void setTitle(String title){ this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getManager() { return manager; }
    public void setManager(String manager) { this.manager = manager; }
    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }
    public Priority getPriority() { return priority; }
    public void setPriority(Priority priority) { this.priority = priority; }
    public Project getProject() { return project; }
    public void setProject() { this.project = project;}
}
