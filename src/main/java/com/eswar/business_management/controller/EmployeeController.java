
package com.eswar.business_management.controller;

import com.eswar.business_management.dto.EmployeeRequestDTO;
import com.eswar.business_management.dto.EmployeeResponseDTO;
import com.eswar.business_management.dto.PageResponseDTO;
import com.eswar.business_management.service.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;
import com.eswar.business_management.dto.PageResponseDTO;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;

    @PostMapping
    public ResponseEntity<EmployeeResponseDTO> createEmployee(
            @Valid @RequestBody EmployeeRequestDTO request) {

        EmployeeResponseDTO response =
                employeeService.createEmployee(request);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping
    public PageResponseDTO<EmployeeResponseDTO> getAllEmployees(
            @RequestParam(defaultValue = "0") int pageNumber,
            @RequestParam(defaultValue = "5") int pageSize,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction) {

        Page<EmployeeResponseDTO> page =employeeService.getAllEmployees(pageNumber, pageSize, sortBy, direction);

        return new PageResponseDTO<>(page);

    }

    @GetMapping("/{id}")
    public ResponseEntity<EmployeeResponseDTO> getEmployeeById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                employeeService.getEmployeeById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EmployeeResponseDTO> updateEmployee(
            @PathVariable Long id,
            @Valid @RequestBody EmployeeRequestDTO request) {

        return ResponseEntity.ok(
                employeeService.updateEmployee(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable Long id) {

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
