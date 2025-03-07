package com.bp.bpstore.domain.inquiry.controller;

import com.bp.bpstore.domain.inquiry.dto.Inquiry.InquiryConditionDto;
import com.bp.bpstore.domain.inquiry.dto.Inquiry.InquiryListResponseDto;
import com.bp.bpstore.domain.inquiry.dto.Inquiry.InquiryRequestDto;
import com.bp.bpstore.domain.inquiry.dto.Inquiry.InquiryResponseDto;
import com.bp.bpstore.domain.inquiry.service.InquiryService;
import jakarta.mail.MessagingException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.mail.MailException;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;


@RestController
@RequiredArgsConstructor


@RequestMapping("/inquiries")
public class InquiryController {

    private final InquiryService inquiryService;

    @PostMapping
    public ResponseEntity<InquiryResponseDto> createInquiry(@Valid @RequestBody InquiryRequestDto inquiryDto, BindingResult bindingResult) throws IOException, MessagingException {

        InquiryResponseDto dto = inquiryService.createInquiry(inquiryDto);

        return ResponseEntity.ok(dto);
    }

    @PostMapping("/list")
    public ResponseEntity<Page<InquiryResponseDto>> getInquiry(@RequestBody InquiryConditionDto inquiryConditionDto) {

        //페이징
        Pageable pageable = PageRequest.of(
                inquiryConditionDto.getPage() != null ? inquiryConditionDto.getPage() : 0,
                inquiryConditionDto.getSize() != null ? inquiryConditionDto.getSize() : 5,
                Sort.by(Sort.Order.desc("createdAt"))
        );
        //User정보

        //검색 조건 Service에서 처리하고, 전체 리스트 불러오기
        Page<InquiryResponseDto> inquiries = inquiryService.getInquiry(pageable, inquiryConditionDto);


        return ResponseEntity.ok(inquiries);
    }

    @GetMapping("/{zipCode}")
    public ResponseEntity<InquiryListResponseDto> getInquiryByZipCode(@PathVariable String zipCode) {
        InquiryListResponseDto response = inquiryService.getInquiryByZipCode(zipCode);
        return ResponseEntity.ok(response);
    }

}
