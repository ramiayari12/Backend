package com.eps.employeemanagement.repository;

import com.eps.employeemanagement.model.Project;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjectRepository extends JpaRepository<Project, Long> {
}