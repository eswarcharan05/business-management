package com.eswar.business_management.repository;
import com.eswar.business_management.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;

import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    List<Employee> findByFirstNameContainingIgnoreCase(String firstName);

    List<Employee> findByDepartment_NameIgnoreCase(String name);

    List<Employee> findByEmailContainingIgnoreCase(String email);

    @EntityGraph(attributePaths = {"department"})
    Page<Employee> findAll(Pageable pageable);
}