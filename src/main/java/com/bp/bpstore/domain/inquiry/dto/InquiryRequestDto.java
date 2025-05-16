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
public class InquiryRequestDto {

    private Long id;

    private String inquiryCode;

    private String reInquiry;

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

    private String createdBy;

    private String createdById;

    private String phoneNum;

    private String email;

    private String adminId;

    private String dataYn;

    private String answerYn;

    private String accessType;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
