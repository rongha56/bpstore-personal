package com.bp.bpstore.domain.inquiry.dto.Inquiry;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AdminEtcInquiryResponseDto {

    private Long id;

    private String content;

    private String sendNo;

    private String createdAt;
}
