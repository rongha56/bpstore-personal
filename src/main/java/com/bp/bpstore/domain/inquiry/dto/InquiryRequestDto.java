package com.bp.bpstore.domain.inquiry.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InquiryRequestDto {

    private Long id;

    private char inquiryCode;

    private String businessNum;

    @NotNull
    private String billingNum;

    private String customerName;
}
