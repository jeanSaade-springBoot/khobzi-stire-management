package com.khobzi.repository;

import com.khobzi.domain.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    java.util.List<Employee> findByActiveTrueOrderByFullNameAsc();
}
