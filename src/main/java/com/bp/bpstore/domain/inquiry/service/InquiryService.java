package com.bp.bpstore.domain.inquiry.service;

import java.io.IOException;

import com.bp.bpstore.domain.inquiry.dto.*;
import jakarta.mail.MessagingException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface InquiryService {
   InquiryResponseDto createInquiry(InquiryRequestDto inquiryDto) throws IOException, MessagingException;

   Page<InquiryResponseDto> getInquiry(Pageable pageable, InquiryConditionDto inquiryConditionDto);

   InquiryListResponseDto getInquiryByZipCode(String zipCode);

   InquiryResponseDto saveInquiry(AdminInquiryRequestDto adminInquiryRequestDto);

   Page<AdminEtcInquiryResponseDto> getEtcInquiry(Pageable pageable, InquiryConditionDto inquiryConditionDto);

   void saveEtcInquiry(AdminEtcInquiryRequestDto adminEtcInquiryRequestDto);

   void deleteEtcInquiry(AdminEtcInquiryRequestDto adminEtcInquiryRequestDto);
}

