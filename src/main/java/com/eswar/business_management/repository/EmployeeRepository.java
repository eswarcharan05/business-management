package com.eswar.business_management.repository;
import com.eswar.business_management.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    List<Employee> findByFirstNameContainingIgnoreCase(String firstName);

    List<Employee> findByDepartmentIgnoreCase(String department);

    List<Employee> findByEmailContainingIgnoreCase(String email);
}

