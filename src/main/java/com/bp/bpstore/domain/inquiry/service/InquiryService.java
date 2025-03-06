package com.bp.bpstore.domain.inquiry.service;

import java.io.IOException;

import com.bp.bpstore.domain.inquiry.dto.InquiryConditionDto;
import com.bp.bpstore.domain.inquiry.dto.InquiryListResponseDto;
import com.bp.bpstore.domain.inquiry.dto.InquiryRequestDto;
import com.bp.bpstore.domain.inquiry.dto.InquiryResponseDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface InquiryService {
   InquiryResponseDto createInquiry(InquiryRequestDto inquiryDto) throws IOException;

   Page<InquiryResponseDto> getInquiry(Pageable pageable, InquiryConditionDto inquiryConditionDto);

   InquiryListResponseDto getInquiryByZipCode(String zipCode);
}

