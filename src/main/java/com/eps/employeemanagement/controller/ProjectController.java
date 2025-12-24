// src/main/java/com/eps/employeemanagement/controller/ProjectController.java
package com.eps.employeemanagement.controller;

import com.eps.employeemanagement.model.Project;
import com.eps.employeemanagement.service.ProjectService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {

    private final ProjectService projectService;

    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }

    @PostMapping
    public Project createProject(@Valid @RequestBody Project project) {
        return projectService.createProject(project);
    }

    @GetMapping
    public List<Project> getAllProjects() {
        return projectService.getAllProjects();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Project> getProjectById(@PathVariable Long id) {
        return ResponseEntity.ok(projectService.getProjectById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Project> updateProject(@PathVariable Long id, @Valid @RequestBody Project details) {
        return ResponseEntity.ok(projectService.updateProject(id, details));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProject(@PathVariable Long id) {
        projectService.deleteProject(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{projectId}/employees/{employeeId}")
    public ResponseEntity<Void> assignEmployee(@PathVariable Long projectId, @PathVariable Long employeeId) {
        projectService.assignEmployee(projectId, employeeId);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{projectId}/employees/{employeeId}")
    public ResponseEntity<Void> removeEmployee(@PathVariable Long projectId, @PathVariable Long employeeId) {
        projectService.removeEmployee(projectId, employeeId);
        return ResponseEntity.noContent().build();
    }
}