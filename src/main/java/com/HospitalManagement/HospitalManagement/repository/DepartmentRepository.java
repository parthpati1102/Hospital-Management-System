package com.HospitalManagement.HospitalManagement.repository;

import com.HospitalManagement.HospitalManagement.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
}