package com.example.demo.repository;

import com.example.demo.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * 
 * Provides CRUD operations for employee data.
 */
@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}

