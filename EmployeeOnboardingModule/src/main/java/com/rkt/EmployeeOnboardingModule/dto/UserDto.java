package com.rkt.EmployeeOnboardingModule.dto;

import jakarta.validation.constraints.*;
import lombok.*;

import java.util.Date;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserDto {

    private Long id; // Optional for update responses

    @NotNull(message = "Code is required")
    @Positive(message = "Code must be a positive number")
    private Long code;

    @NotBlank(message = "Name is required")
    @Size(max = 100, message = "Name must not exceed 100 characters")
    private String name;

    @Min(value = 18, message = "Minimum age should be 18")
    @Max(value = 65, message = "Maximum age should be 65")
    private int age;

    @Email(message = "Invalid email format")
    @NotBlank(message = "Email is required")
    @Size(max = 100, message = "Email must not exceed 100 characters")
    private String email;

    @NotBlank(message = "Password is required")
    @Pattern(
            regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$",
            message = "Password must be at least 8 characters long, include an uppercase letter, a lowercase letter, a digit, and a special character"
    )
    private String password;

    @NotNull(message = "Manager ID is required")
    private Long manager;

    @Min(value = 0, message = "Status must be 0 or 1")
    @Max(value = 1, message = "Status must be 0 or 1")
    private int status;

    // Optional field for tracking acknowledgment date
    private Date lastAssetAckSent;
}
