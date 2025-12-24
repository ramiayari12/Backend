package com.eps.employeemanagement.service;

import com.eps.employeemanagement.model.Employee;
import com.eps.employeemanagement.model.Department;
import com.eps.employeemanagement.model.EmployeeProfile;
import com.eps.employeemanagement.repository.EmployeeRepository;
import com.eps.employeemanagement.repository.DepartmentRepository;
import com.eps.employeemanagement.repository.EmployeeProfileRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final EmployeeProfileRepository employeeProfileRepository;
    private final DepartmentRepository departmentRepository;

    public EmployeeService(EmployeeRepository employeeRepository,
                           EmployeeProfileRepository employeeProfileRepository,
                           DepartmentRepository departmentRepository) {
        this.employeeRepository = employeeRepository;
        this.employeeProfileRepository = employeeProfileRepository;
        this.departmentRepository = departmentRepository;
    }

    public List<Employee> getAllEmployees() {
        return employeeRepository.findAllWithProjectsAndProfile();
    }

    public Employee getEmployeeById(Long id) {
        return employeeRepository.findByIdWithProjectsAndProfile(id)
                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));
    }

    @Transactional
    public Employee createEmployee(Employee employee) {
        // Preserve incoming profile data, then save employee first (without profile)
        EmployeeProfile incomingProfile = employee.getProfile();
        employee.setProfile(null);
        // Validate & attach department if provided
        if (employee.getDepartment() != null && employee.getDepartment().getId() != null) {
            Long deptId = employee.getDepartment().getId();
                Department dept = departmentRepository.findById(deptId)
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Department not found with id: " + deptId));
            employee.setDepartment(dept);
        } else {
            employee.setDepartment(null);
        }
        Employee savedEmployee = employeeRepository.save(employee);
        
        // Create profile if provided in the request
        if (incomingProfile != null) {
            EmployeeProfile profile = new EmployeeProfile();
            profile.setPosition(incomingProfile.getPosition());
            profile.setSalary(incomingProfile.getSalary());
            profile.setAddress(incomingProfile.getAddress());
            profile.setPhone(incomingProfile.getPhone());
            // associate and persist via employee to let @MapsId work correctly
            profile.setEmployee(savedEmployee);
            savedEmployee.setProfile(profile);
            savedEmployee = employeeRepository.save(savedEmployee);
        }

        return savedEmployee;
    }

    @Transactional
    public Employee updateEmployee(Long id, Employee employeeDetails) {
        Employee employee = getEmployeeById(id);
        employee.setFirstName(employeeDetails.getFirstName());
        employee.setLastName(employeeDetails.getLastName());
        employee.setEmail(employeeDetails.getEmail());
        employee.setPhone(employeeDetails.getPhone());
        employee.setHireDate(employeeDetails.getHireDate());
        employee.setStatus(employeeDetails.getStatus());
        // Validate & attach department if provided
        if (employeeDetails.getDepartment() != null && employeeDetails.getDepartment().getId() != null) {
            Long deptId = employeeDetails.getDepartment().getId();
                Department dept = departmentRepository.findById(deptId)
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Department not found with id: " + deptId));
            employee.setDepartment(dept);
        } else {
            employee.setDepartment(null);
        }
        employee.setProjects(employeeDetails.getProjects());
        
        // Update profile if provided
        if (employeeDetails.getProfile() != null) {
            if (employee.getProfile() == null) {
                EmployeeProfile profile = new EmployeeProfile();
                profile.setId(id);
                profile.setPosition(employeeDetails.getProfile().getPosition());
                profile.setSalary(employeeDetails.getProfile().getSalary());
                profile.setAddress(employeeDetails.getProfile().getAddress());
                profile.setPhone(employeeDetails.getProfile().getPhone());
                profile.setEmployee(employee);
                employeeProfileRepository.save(profile);
                employee.setProfile(profile);
            } else {
                employee.getProfile().setPosition(employeeDetails.getProfile().getPosition());
                employee.getProfile().setSalary(employeeDetails.getProfile().getSalary());
                employee.getProfile().setAddress(employeeDetails.getProfile().getAddress());
                employee.getProfile().setPhone(employeeDetails.getProfile().getPhone());
                employeeProfileRepository.save(employee.getProfile());
            }
        }
        
        return employeeRepository.save(employee);
    }

    public void deleteEmployee(Long id) {
        Employee employee = getEmployeeById(id);
        employeeRepository.delete(employee);
    }
}
