package com.taskline.taskline.service;

//import com.taskline.taskline.model.Task;
import com.taskline.taskline.entity.Task;
import com.taskline.taskline.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


@Service
public class TaskService {
//    private ArrayList<Task> tasks = new ArrayList<>();
//
//    public void addTask(Task task){}
//    public void removeTask(String title){}

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository){
        this.taskRepository = taskRepository;
    }

    public List<Task> findByProjectId(Long projectId){
        return taskRepository.findByProject_ProjectId(projectId);
    }
}
