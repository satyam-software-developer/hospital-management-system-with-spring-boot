package com.satyam.code.hospitalManagement.repository;

import com.satyam.code.hospitalManagement.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
}