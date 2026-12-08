
package com.eswar.business_management.dto;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
public class EmployeeRequestDTO {

    @NotBlank
    private String firstName;

    @NotBlank
    private String lastName;

    @NotBlank
    @Email
    private String email;

    @NotNull
    @Positive
    private Long departmentId;

    @NotNull
    @Positive
    private BigDecimal salary;

    @NotNull
    @PastOrPresent
    private LocalDate joiningDate;
}
