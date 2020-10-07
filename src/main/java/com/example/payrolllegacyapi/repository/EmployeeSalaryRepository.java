package com.example.payrolllegacyapi.repository;

import com.example.payrolllegacyapi.model.EmployeeSalary;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeSalaryRepository extends JpaRepository<EmployeeSalary, String> {
    List<EmployeeSalary> findByDepartment(String department);
}
