package com.bp.bpstore.domain.inquiry.service;

import java.io.IOException;
import com.bp.bpstore.domain.inquiry.dto.InquiryRequestDto;
import com.bp.bpstore.domain.inquiry.dto.InquiryResponseDto;

public interface InquiryService {
   InquiryResponseDto createInquiry(InquiryRequestDto inquiryDto) throws IOException;

}
