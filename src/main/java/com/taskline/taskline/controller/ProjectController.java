package com.taskline.taskline.controller;

import com.taskline.taskline.entity.Project;
import com.taskline.taskline.service.ProjectService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
//@RequestMapping("/api")
public class ProjectController {

    private final ProjectService projectService;

    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }

    @GetMapping("/api/projects")
    public List<Project> getProjects() {

        return projectService.findAll();
    }

    @PostMapping("/projects/create")
    @ResponseBody
    public String createProject(
            @RequestParam String projectName,
            @RequestParam String dueDate) {

        Project project = new Project();

        project.setProjectName(projectName);
        project.setDueDate(dueDate);

//        projectService.save(project);

        Project savedProject = projectService.save(project);

        return "프로젝트 생성 성공";
    }

    //프로젝트 삭제
    @DeleteMapping("/projects/delete/{projectId}")
    public String deleteProject(@PathVariable Long projectId){
        projectService.delete(projectId);

        return "프로젝트 삭제 성공";
    }

    @PutMapping("/projects/update/{projectId}")
    @ResponseBody
    public String updateProject(
            @PathVariable Long projectId,
            @RequestParam String projectName,
            @RequestParam String dueDate){
        projectService.update(projectId, projectName, dueDate);

        return "프로젝트 수정 성공";
    }

//    @GetMapping("/project/{projectId}")
//    public String projectDetail(
//            @PathVariable Long projectId) {
//
//        return "project_detail";
//    }

    @GetMapping("/api/projects/{projectId}")
    public Project getProject( @PathVariable Long projectId){
        return projectService.findById(projectId);
    }
}