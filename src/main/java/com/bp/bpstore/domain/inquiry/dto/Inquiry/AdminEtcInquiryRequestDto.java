package com.bp.bpstore.domain.inquiry.dto.Inquiry;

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

    private String inquiryCode;

    private String businessNum;

    private String customerName;

    private String billingNum;
}
