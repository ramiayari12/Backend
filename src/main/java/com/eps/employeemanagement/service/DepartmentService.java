package com.eps.employeemanagement.service;

import com.eps.employeemanagement.model.Department;
import com.eps.employeemanagement.repository.DepartmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentService {

    private final DepartmentRepository departmentRepository;

    public DepartmentService(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }

    public List<Department> getAllDepartments() {
        return departmentRepository.findAll();
    }

    public Department getDepartmentById(Long id) {
        return departmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Department not found"));
    }

    public Department createDepartment(Department department) {
        return departmentRepository.save(department);
    }

    public Department updateDepartment(Long id, Department details) {
        Department dept = getDepartmentById(id);
        dept.setName(details.getName());
        dept.setLocation(details.getLocation());
        dept.setDescription(details.getDescription());      // Fixed: now updates description
        dept.setBudget(details.getBudget());                // Fixed: now updates budget
        return departmentRepository.save(dept);
    }

    public void deleteDepartment(Long id) {
        departmentRepository.delete(getDepartmentById(id));
    }
}