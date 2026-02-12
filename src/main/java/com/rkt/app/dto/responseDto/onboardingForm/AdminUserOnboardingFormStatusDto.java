package com.rkt.app.dto.responseDto.onboardingForm;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AdminUserOnboardingFormStatusDto {

    private Long userId;
    private String name;
    private Long employeeCode;

    @JsonProperty("ESIC")
    private Integer ESIC;

    @JsonProperty("PF")
    private Integer PF;

    @JsonProperty("JOINING")
    private Integer JOINING;

    @JsonProperty("NOMINATION_DECLARATION")
    private Integer NOMINATION_DECLARATION;

    @JsonProperty("NON_DISCLOSURE_AGREEMENT")
    private Integer NON_DISCLOSURE_AGREEMENT;

    @JsonProperty("PAYMENT_GRATUITY")
    private Integer PAYMENT_GRATUITY;

    @JsonProperty("REVISED")
    private Integer REVISED;
}
