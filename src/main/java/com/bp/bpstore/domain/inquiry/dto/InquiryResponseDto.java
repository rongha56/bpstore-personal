package com.bp.bpstore.domain.inquiry.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InquiryResponseDto {

    private Long id;

    private char inquiryCode;

    private String businessNum;

    private String customerName;

    @NotNull
    private String billingNum;

    private String telNum;

    private String zipCode;

    private String addrCode;

    private String addrCode2;

    private String addrCode3;

    private String corporateNum;

    private String etcContent;

    private Character leadYn;

    private long totalCount;

    private String createdBy;

    private String createdById;

    private String updatedBy;

    private String updatedById;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
