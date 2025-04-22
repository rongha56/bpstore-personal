package com.bp.bpstore.domain.inquiry.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AdminEtcInquiryRequestDto {

    private Long id;

    private String sendNo;

    private String inquiryCode;

    private String businessNum;

    private String customerName;

    private String billingNum;

    private String telNum;

    private String zipCode;

    private String addrCode;

    private String addrCode2;

    private String addrCode3;

    private String corporateNum;

    private String etcContent;
}
