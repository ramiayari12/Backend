// src/main/java/com/eps/employeemanagement/service/EmployeeProfileService.java
package com.eps.employeemanagement.service;

import com.eps.employeemanagement.model.Employee;
import com.eps.employeemanagement.model.EmployeeProfile;
import com.eps.employeemanagement.repository.EmployeeRepository;
import com.eps.employeemanagement.repository.EmployeeProfileRepository;
import org.springframework.stereotype.Service;

@Service
public class EmployeeProfileService {

    private final EmployeeProfileRepository profileRepository;
    private final EmployeeRepository employeeRepository;

    public EmployeeProfileService(EmployeeProfileRepository profileRepository, EmployeeRepository employeeRepository) {
        this.profileRepository = profileRepository;
        this.employeeRepository = employeeRepository;
    }

    public EmployeeProfile createProfile(Long employeeId, EmployeeProfile profile) {
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + employeeId));
        profile.setId(employeeId);
        profile.setEmployee(employee);
        return profileRepository.save(profile);
    }

    public EmployeeProfile getProfileByEmployeeId(Long employeeId) {
        return profileRepository.findById(employeeId)
                .orElseThrow(() -> new RuntimeException("Profile not found for employee id: " + employeeId));
    }

    public EmployeeProfile updateProfile(Long employeeId, EmployeeProfile details) {
        EmployeeProfile profile = getProfileByEmployeeId(employeeId);
        profile.setPosition(details.getPosition());
        profile.setSalary(details.getSalary());
        return profileRepository.save(profile);
    }

    public void deleteProfile(Long employeeId) {
        if (!profileRepository.existsById(employeeId)) {
            throw new RuntimeException("Profile not found for employee id: " + employeeId);
        }
        profileRepository.deleteById(employeeId);
    }
}