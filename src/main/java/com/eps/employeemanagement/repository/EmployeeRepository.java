package com.eps.employeemanagement.repository;

import com.eps.employeemanagement.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    @Query("SELECT distinct e FROM Employee e LEFT JOIN FETCH e.projects LEFT JOIN FETCH e.profile")
    List<Employee> findAllWithProjectsAndProfile();

    @Query("SELECT e FROM Employee e LEFT JOIN FETCH e.projects LEFT JOIN FETCH e.profile WHERE e.id = :id")
    Optional<Employee> findByIdWithProjectsAndProfile(Long id);
}