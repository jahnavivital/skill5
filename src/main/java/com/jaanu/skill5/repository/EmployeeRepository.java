package com.jaanu.skill5.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.jaanu.skill5.entity.Employee;

public interface EmployeeRepository
        extends JpaRepository<Employee, Long> {
}