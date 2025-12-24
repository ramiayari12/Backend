// src/main/java/com/eps/employeemanagement/controller/EmployeeProfileController.java
package com.eps.employeemanagement.controller;

import com.eps.employeemanagement.model.EmployeeProfile;
import com.eps.employeemanagement.service.EmployeeProfileService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/profiles")
public class EmployeeProfileController {

    private final EmployeeProfileService profileService;

    public EmployeeProfileController(EmployeeProfileService profileService) {
        this.profileService = profileService;
    }

    @PostMapping("/employee/{employeeId}")
    public EmployeeProfile createProfile(@PathVariable Long employeeId, @Valid @RequestBody EmployeeProfile profile) {
        return profileService.createProfile(employeeId, profile);
    }

    @GetMapping("/employee/{employeeId}")
    public ResponseEntity<EmployeeProfile> getProfileByEmployeeId(@PathVariable Long employeeId) {
        return ResponseEntity.ok(profileService.getProfileByEmployeeId(employeeId));
    }

    @PutMapping("/employee/{employeeId}")
    public ResponseEntity<EmployeeProfile> updateProfile(@PathVariable Long employeeId, @Valid @RequestBody EmployeeProfile details) {
        return ResponseEntity.ok(profileService.updateProfile(employeeId, details));
    }

    @DeleteMapping("/employee/{employeeId}")
    public ResponseEntity<Void> deleteProfile(@PathVariable Long employeeId) {
        profileService.deleteProfile(employeeId);
        return ResponseEntity.noContent().build();
    }
}