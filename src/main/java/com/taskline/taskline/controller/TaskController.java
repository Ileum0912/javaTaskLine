package com.taskline.taskline.controller;

import com.taskline.taskline.entity.Task;
import com.taskline.taskline.service.TaskService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class TaskController {
    private final TaskService taskService;

    public TaskController(TaskService taskService){
        this.taskService = taskService;
    }

    @GetMapping("/api/projects/{projectId}/tasks")
    public List<Task> getTasks(@PathVariable Long projectId){
        return taskService.findByProjectId(projectId);
    }

    @GetMapping("/tasks")
    public String tasks(){

        return "업무 목록 페이지";
    }
}