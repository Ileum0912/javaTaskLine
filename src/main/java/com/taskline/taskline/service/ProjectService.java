package com.taskline.taskline.service;

import com.taskline.taskline.entity.Project;
import com.taskline.taskline.repository.ProjectRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjectService {
    private final ProjectRepository projectRepository;

    public ProjectService(ProjectRepository projectRepository){
        this.projectRepository = projectRepository;
    }

    // 전체 프로젝트 조회
    public List<Project> findAll() {
        return projectRepository.findAll();
    }

    // 프로젝트 저장
    public Project save(Project project) {

        return projectRepository.save(project);
    }

    //프로젝트 삭제
    public void delete(Long projectId) {
        projectRepository.deleteById(projectId);
    }

    public Project update(Long projectId, String projectName, String dueDate){
        Project project = projectRepository.findById(projectId).orElseThrow();

        project.setProjectName(projectName);
        project.setDueDate(dueDate);

        return projectRepository.save(project);
    }

    public Project findById(Long projectId){
        return projectRepository.findById(projectId).orElseThrow();
    }
}
