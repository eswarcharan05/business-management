
package com.eswar.business_management.service;

import com.eswar.business_management.dto.EmployeeRequestDTO;
import com.eswar.business_management.dto.EmployeeResponseDTO;
import com.eswar.business_management.entity.Employee;
import com.eswar.business_management.repository.EmployeeRepository;
import com.eswar.business_management.exception.EmployeeNotFoundException;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    // Convert Entity into Response DTO
    private EmployeeResponseDTO convertToResponseDTO(Employee employee) {

        return new EmployeeResponseDTO(
                employee.getId(),
                employee.getFirstName(),
                employee.getLastName(),
                employee.getEmail(),
                employee.getDepartment(),
                employee.getSalary(),
                employee.getJoiningDate()
        );
    }

    // CREATE employee
    public EmployeeResponseDTO createEmployee(EmployeeRequestDTO request) {

        Employee employee = new Employee();

        employee.setFirstName(request.getFirstName());
        employee.setLastName(request.getLastName());
        employee.setEmail(request.getEmail());
        employee.setDepartment(request.getDepartment());
        employee.setSalary(request.getSalary());
        employee.setJoiningDate(request.getJoiningDate());

        Employee savedEmployee = employeeRepository.save(employee);

        return convertToResponseDTO(savedEmployee);
    }

    // GET all employees
//    public List<EmployeeResponseDTO> getAllEmployees() {
//
//        return employeeRepository.findAll()
//                .stream()
//                .map(this::convertToResponseDTO)
//                .toList();
//    }

    // GET employee by ID
    public EmployeeResponseDTO getEmployeeById(Long id) {

        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() ->
                        new EmployeeNotFoundException("Employee not found with ID: " + id));

        return convertToResponseDTO(employee);
    }



    // UPDATE employee
    public EmployeeResponseDTO updateEmployee(
            Long id, EmployeeRequestDTO request) {

        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() ->
                        new EmployeeNotFoundException("Employee not found with ID: " + id));

        employee.setFirstName(request.getFirstName());
        employee.setLastName(request.getLastName());
        employee.setEmail(request.getEmail());
        employee.setDepartment(request.getDepartment());
        employee.setSalary(request.getSalary());
        employee.setJoiningDate(request.getJoiningDate());

        Employee updatedEmployee = employeeRepository.save(employee);

        return convertToResponseDTO(updatedEmployee);
    }

    // DELETE employee
    public void deleteEmployee(Long id) {

        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() ->
                        new EmployeeNotFoundException("Employee not found with ID: " + id));

        employeeRepository.delete(employee);
    }

    public Page<EmployeeResponseDTO> getAllEmployees(
            int page,
            int size,
            String sortBy,
            String direction) {
        if (page < 0) {
            throw new IllegalArgumentException("Page number cannot be negative");
        }

        if (size <= 0 || size > 100) {
            throw new IllegalArgumentException("Page size must be between 1 and 100");
        }
        Sort sort = direction.equalsIgnoreCase("desc") ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        return employeeRepository.findAll(pageable)
                .map(this::convertToResponseDTO);
    }
    public List<EmployeeResponseDTO> searchEmployeesByFirstName(String firstName){
        List<Employee> employees = employeeRepository.findByFirstNameContainingIgnoreCase(firstName);
        return employees.stream()
                .map(this::convertToResponseDTO)
                .toList();
    }
    public List<EmployeeResponseDTO> searchEmployeesByDepartment(String department) {

        List<Employee> employees =
                employeeRepository.findByDepartmentIgnoreCase(department);

        return employees.stream()
                .map(this::convertToResponseDTO)
                .toList();
    }

    public List<EmployeeResponseDTO> searchEmployeesByEmail(String email) {

        List<Employee> employees =
                employeeRepository.findByEmailContainingIgnoreCase(email);

        return employees.stream()
                .map(this::convertToResponseDTO)
                .toList();
    }
}
