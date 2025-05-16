package com.bp.bpstore.domain.inquiry.dto;

import com.bp.bpstore.domain.user.dto.UserResponseDto;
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

    private String inquiryCode;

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

    private String leadYn;

    private String createdBy;

    private String createdById;

    private String email;

    private String phoneNum;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    private String adminId;

    private String adminName;

    private String adminPhoneNum;

    private String sceneYn;

    private String building;

    private String rnYn;

    private String electric;

    private String inHouse;

    private String answerEtc;

    private String useYn;

    private String arpu;

    private String smeLines;

    private String phoneLines;

    private String dataYn;

    private String accessType;

    private String answerYn;

    private UserResponseDto userDto;
}
