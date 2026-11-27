
package com.eswar.business_management.controller;

import com.eswar.business_management.dto.EmployeeRequestDTO;
import com.eswar.business_management.dto.EmployeeResponseDTO;
import com.eswar.business_management.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    // CREATE employee
    @PostMapping
    public ResponseEntity<EmployeeResponseDTO> createEmployee(
            @Valid @RequestBody EmployeeRequestDTO request) {

        EmployeeResponseDTO response =
                employeeService.createEmployee(request);

        return new ResponseEntity<>(
                response, HttpStatus.CREATED);
    }

    // GET all employees
//    @GetMapping
//    public ResponseEntity<List<EmployeeResponseDTO>> getAllEmployees() {
//
//        return ResponseEntity.ok(
//                employeeService.getAllEmployees());
//    }

    @GetMapping
    public Page<EmployeeResponseDTO> getAllEmployees(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction) {
        return employeeService.getAllEmployees(
                page, size, sortBy, direction
        );
    }
    // GET employee by ID
    @GetMapping("/{id}")
    public ResponseEntity<EmployeeResponseDTO> getEmployeeById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                employeeService.getEmployeeById(id));
    }

    // UPDATE employee
    @PutMapping("/{id}")
    public ResponseEntity<EmployeeResponseDTO> updateEmployee(
            @PathVariable Long id,
            @Valid @RequestBody EmployeeRequestDTO request) {

        return ResponseEntity.ok(
                employeeService.updateEmployee(id, request));
    }

    // DELETE employee
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployee(
            @PathVariable Long id) {

        employeeService.deleteEmployee(id);

        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search")
    public List<EmployeeResponseDTO> searchEmployees(
            @RequestParam String firstName) {

        return employeeService.searchEmployeesByFirstName(firstName);
    }

    @GetMapping("/search/department")
    public List<EmployeeResponseDTO> searchEmployeesByDepartment(
            @RequestParam String department) {

        return employeeService.searchEmployeesByDepartment(department);
    }
    @GetMapping("/search/email")
    public List<EmployeeResponseDTO> searchEmployeesByEmail(
            @RequestParam String email) {

        return employeeService.searchEmployeesByEmail(email);
    }
}
