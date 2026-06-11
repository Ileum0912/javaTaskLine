package com.taskline.taskline.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


@Controller
public class PageController {

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @GetMapping("/signup")
    public String signupPage() {
        return "signup";
    }

    @GetMapping("/index")
    public String index() {
        return "index";
    }

    @GetMapping("/projects")
    public String projects() {
        return "projects";
    }

    @GetMapping("/pipelines")
    public String pipelines() {
        return "pipelines";
    }

    @GetMapping("/reports")
    public String reports() {
        return "reports";
    }

//    @GetMapping("/profile")
//    public String profile() {
//        return "profile";
//    }


    @GetMapping("/projects/{projectId}")
    public String projectDetail( @PathVariable Long projectId ) {
        return "project_detail";
    }

    @GetMapping("/task/{taskId}")
    public String taskDetail( @PathVariable Long taskId) {
        return "task";
    }
//    @Controller
//    public class TaskController{
//
//    }
}