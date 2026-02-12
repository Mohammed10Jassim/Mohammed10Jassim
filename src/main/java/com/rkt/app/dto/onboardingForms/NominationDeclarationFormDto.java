package com.rkt.app.dto.onboardingForms;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NominationDeclarationFormDto {

    @NotBlank(message = "Employee name is required")
    @Size(max = 100, message = "Employee name must not exceed 100 characters")
    private String employeeName;

    @NotBlank(message = "Father name is required")
    @Size(max = 100, message = "Father name must not exceed 100 characters")
    private String fatherName;

    @NotBlank(message = "Designation is required")
    private String designation;

    @NotBlank(message = "Nominee name is required")
    @Size(max = 100, message = "Nominee name must not exceed 100 characters")
    private String nomineeName;

    @NotBlank(message = "Nominee relation is required")
    private String nomineeRelation;

    @NotBlank(message = "Employee signature is required")
    private String employeeSignature;

    @NotBlank(message = "Present address is required")
    @Size(max = 500, message = "Present address is too long")
    private String presentAddress;

    @NotBlank(message = "Permanent address is required")
    @Size(max = 500, message = "Permanent address is too long")
    private String permanentAddress;

    @NotBlank(message = "Witness name 1 is required")
    private String witnessName1;

    @NotBlank(message = "Witness name 2 is required")
    private String witnessName2;

    @NotBlank(message = "Witness signature 1 is required")
    private String witness1Signature;

    @NotBlank(message = "Witness signature 2 is required")
    private String witness2Signature;


}
