package com.taskline.taskline.repository;

import com.taskline.taskline.entity.Project;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjectRepository extends JpaRepository<Project, Long> {
}