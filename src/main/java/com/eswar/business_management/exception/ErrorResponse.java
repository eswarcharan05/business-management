
package com.eswar.business_management.exception;

import lombok.Getter;
import lombok.AllArgsConstructor;

@Getter
@AllArgsConstructor
public class ErrorResponse {

    private int status;

    private String error;

    private String message;
}
