package com.example.springPostgreExample.repository;

import com.example.springPostgreExample.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee,Long> {
}
