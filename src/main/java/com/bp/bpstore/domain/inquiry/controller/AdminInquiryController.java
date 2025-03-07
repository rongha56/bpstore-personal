package com.bp.bpstore.domain.inquiry.controller;

import com.bp.bpstore.domain.inquiry.dto.Inquiry.InquiryConditionDto;
import com.bp.bpstore.domain.inquiry.dto.Inquiry.InquiryRequestDto;
import com.bp.bpstore.domain.inquiry.dto.Inquiry.InquiryResponseDto;
import com.bp.bpstore.domain.inquiry.service.InquiryService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/inquiries")
@RequiredArgsConstructor
public class AdminInquiryController {

    private final InquiryService inquiryService;

    /* 전체 문의 목록 */
    @PostMapping
    public ResponseEntity<Page<InquiryResponseDto>> getInquiry(@RequestBody InquiryConditionDto inquiryConditionDto) {

        Pageable pageable = PageRequest.of(
                inquiryConditionDto.getPage() != null ? inquiryConditionDto.getPage() : 0,
                inquiryConditionDto.getSize() != null ? inquiryConditionDto.getSize() : 10,
                Sort.by(Sort.Order.desc("createdAt"))
        );

        Page<InquiryResponseDto> inquiries = inquiryService.getInquiry(pageable, inquiryConditionDto);

        return ResponseEntity.ok(inquiries);
    }

    /* 문의 등록 및 수정 */
    @PostMapping(path ={"/create", "/update/{id}"})
    public ResponseEntity<String> createUpdateInquiry(@PathVariable Long id, @RequestBody InquiryRequestDto inquiryRequestDto) {

        return null;
    }

}
