package com.bp.bpstore.domain.inquiry.dto.Inquiry;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class InquiryListResponseDto {
    private List<InquiryResponseDto> inquiries;
    private long totalCount;
}
