
package com.eswar.business_management.service;

import com.eswar.business_management.dto.DepartmentRequestDTO;
import com.eswar.business_management.dto.DepartmentResponseDTO;
import com.eswar.business_management.entity.Department;
import com.eswar.business_management.exception.DepartmentNotFoundException;
import com.eswar.business_management.exception.DuplicateDepartmentException;
import com.eswar.business_management.repository.DepartmentRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DepartmentService {

    private final DepartmentRepository departmentRepository;



    @Transactional
    public DepartmentResponseDTO createDepartment(DepartmentRequestDTO request) {
        if (departmentRepository.existsByNameIgnoreCase(request.getName())) {
            throw new DuplicateDepartmentException(
                    "Department already exists: " + request.getName()
            );
        }
        Department department = new Department();
        department.setName(request.getName());

        Department savedDepartment = departmentRepository.save(department);

        return new DepartmentResponseDTO(
                savedDepartment.getId(),
                savedDepartment.getName()
        );
    }

    @Transactional(readOnly = true)
    public List<DepartmentResponseDTO> getAllDepartments() {

        return departmentRepository.findAll()
                .stream()
                .map(department -> new DepartmentResponseDTO(
                        department.getId(),
                        department.getName()
                ))
                .toList();
    }

    @Transactional(readOnly = true)
    public DepartmentResponseDTO getDepartmentById(Long id) {

        Department department = departmentRepository.findById(id)
                .orElseThrow(() ->
                        new DepartmentNotFoundException(
                                "Department not found with ID: " + id
                        ));
        return new DepartmentResponseDTO(
                department.getId(),
                department.getName()
        );
    }
}
