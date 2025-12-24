// src/main/java/com/eps/employeemanagement/service/ProjectService.java
package com.eps.employeemanagement.service;

import com.eps.employeemanagement.model.Project;
import com.eps.employeemanagement.model.Employee;
import com.eps.employeemanagement.repository.ProjectRepository;
import com.eps.employeemanagement.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjectService {

    private final ProjectRepository projectRepository;
    private final EmployeeRepository employeeRepository;

    public ProjectService(ProjectRepository projectRepository, EmployeeRepository employeeRepository) {
        this.projectRepository = projectRepository;
        this.employeeRepository = employeeRepository;
    }

    public List<Project> getAllProjects() {
        return projectRepository.findAll();
    }

    public Project getProjectById(Long id) {
        return projectRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Project not found with id: " + id));
    }

    public Project createProject(Project project) {
        return projectRepository.save(project);
    }

    public Project updateProject(Long id, Project details) {
        Project project = getProjectById(id);
        project.setName(details.getName());
        project.setDescription(details.getDescription());
        project.setBudget(details.getBudget());
        project.setStatus(details.getStatus());
        project.setStartDate(details.getStartDate());
        project.setEndDate(details.getEndDate());
        project.setPriority(details.getPriority());
        return projectRepository.save(project);
    }

    public void deleteProject(Long id) {
        Project project = getProjectById(id);
        if (!project.getEmployees().isEmpty()) {
            throw new RuntimeException("Cannot delete project with assigned employees");
        }
        projectRepository.delete(project);
    }

    public void assignEmployee(Long projectId, Long employeeId) {
        Project project = getProjectById(projectId);
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + employeeId));

        // Modify the owning side (Employee.projects) to persist the relationship
        if (employee.getProjects() == null) {
            employee.setProjects(new java.util.ArrayList<>());
        }
        if (!employee.getProjects().contains(project)) {
            employee.getProjects().add(project);
            employeeRepository.save(employee);
        }
    }

    public void removeEmployee(Long projectId, Long employeeId) {
        Project project = getProjectById(projectId);
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + employeeId));

        // Remove on owning side
        if (employee.getProjects() != null && employee.getProjects().contains(project)) {
            employee.getProjects().remove(project);
            employeeRepository.save(employee);
        }
    }
}