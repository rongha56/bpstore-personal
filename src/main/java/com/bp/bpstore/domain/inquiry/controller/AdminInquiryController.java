package com.bp.bpstore.domain.inquiry.controller;

import com.bp.bpstore.domain.inquiry.dto.Inquiry.AdminInquiryRequestDto;
import com.bp.bpstore.domain.inquiry.dto.Inquiry.InquiryConditionDto;
import com.bp.bpstore.domain.inquiry.dto.Inquiry.InquiryRequestDto;
import com.bp.bpstore.domain.inquiry.dto.Inquiry.InquiryResponseDto;
import com.bp.bpstore.domain.inquiry.service.InquiryService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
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
    private final ModelMapper modelMapper;

    /* [홈페이지 문의] 전체 문의 목록 */
    @PostMapping
    public ResponseEntity<Page<InquiryResponseDto>> getInquiry(@RequestBody InquiryConditionDto inquiryConditionDto) {

        Pageable pageable = PageRequest.of(
                inquiryConditionDto.getPage() != null ? inquiryConditionDto.getPage() : 0,
                inquiryConditionDto.getSize() != null ? inquiryConditionDto.getSize() : 5,
                Sort.by(Sort.Order.desc("createdAt"))
        );
        Pageable pageable2 = PageRequest.of(
                inquiryConditionDto.getPage() != null ? inquiryConditionDto.getPage() : 0,
                inquiryConditionDto.getSize() != null ? inquiryConditionDto.getSize() : 5,
                Sort.by(Sort.Order.desc("createdAt"))
        );

        Page<InquiryResponseDto> inquiries = inquiryService.getInquiry(pageable, inquiryConditionDto);

        Page<InquiryResponseDto> etcInquiries = inquiryService.getEtcInquiry(pageable2, inquiryConditionDto);

        return ResponseEntity.ok(inquiries);
    }

    /* [홈페이지 문의] 문의 등록 및 수정 */
    @PostMapping("/save")
    public ResponseEntity<String> saveInquiry(@RequestBody AdminInquiryRequestDto adminInquiryRequestDto) {

        inquiryService.saveInquiry(adminInquiryRequestDto);

        return ResponseEntity.ok("문의 답변이 정상적으로 완료되었습니다.");
    }

    /* [기타접수] 문의 등록 및 수정 */


}
