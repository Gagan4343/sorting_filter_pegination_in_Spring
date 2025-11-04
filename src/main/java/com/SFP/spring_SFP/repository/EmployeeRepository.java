package com.SFP.spring_SFP.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.SFP.spring_SFP.model.Employees;

public interface EmployeeRepository extends JpaRepository<Employees, Long> {
  List<Employees> findByDepartment(String department);
}
