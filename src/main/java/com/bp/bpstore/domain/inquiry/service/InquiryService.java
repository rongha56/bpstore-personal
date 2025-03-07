package com.bp.bpstore.domain.inquiry.service;

import java.io.IOException;

import com.bp.bpstore.domain.inquiry.dto.Inquiry.InquiryConditionDto;
import com.bp.bpstore.domain.inquiry.dto.Inquiry.InquiryListResponseDto;
import com.bp.bpstore.domain.inquiry.dto.Inquiry.InquiryRequestDto;
import com.bp.bpstore.domain.inquiry.dto.Inquiry.InquiryResponseDto;
import jakarta.mail.MessagingException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface InquiryService {
   InquiryResponseDto createInquiry(InquiryRequestDto inquiryDto) throws IOException, MessagingException;

   Page<InquiryResponseDto> getInquiry(Pageable pageable, InquiryConditionDto inquiryConditionDto);

   InquiryListResponseDto getInquiryByZipCode(String zipCode);
}

