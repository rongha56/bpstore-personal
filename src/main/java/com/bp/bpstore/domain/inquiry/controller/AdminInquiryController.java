package com.bp.bpstore.domain.inquiry.controller;

import com.bp.bpstore.common.security.CustomUserDetails;
import com.bp.bpstore.domain.inquiry.dto.*;
import com.bp.bpstore.domain.inquiry.service.InquiryService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/admin/inquiries")
@RequiredArgsConstructor
public class AdminInquiryController {

    private final InquiryService inquiryService;
    private final ModelMapper modelMapper;

    /* [홈페이지 문의] 전체 문의 목록 */
    @PostMapping
    public ResponseEntity<Map<String, Object>> getInquiry(@RequestBody InquiryConditionDto inquiryConditionDto) {

        Pageable pageable = PageRequest.of(
                inquiryConditionDto.getPage() != null ? inquiryConditionDto.getPage() : 0,
                inquiryConditionDto.getSize() != null ? inquiryConditionDto.getSize() : 5,
                Sort.by(Sort.Order.desc("createdAt"))
        );
        Pageable pageable2 = PageRequest.of(
                inquiryConditionDto.getPage() != null ? inquiryConditionDto.getEtcPage() : 0,
                inquiryConditionDto.getSize() != null ? inquiryConditionDto.getEtcSize() : 5,
                Sort.by(Sort.Order.desc("createdAt"))
        );

        Page<InquiryResponseDto> inquiries = inquiryService.getInquiry(pageable, inquiryConditionDto);

        Page<AdminEtcInquiryResponseDto> etcInquiries = inquiryService.getEtcInquiry(pageable2, inquiryConditionDto);

        Map<String, Object> response = new HashMap<>();
        response.put("inquiries", inquiries);
        response.put("etcInquiries", etcInquiries);

        return ResponseEntity.ok(response);
    }

    /* [홈페이지 문의] 문의 등록 및 수정 */
    @PostMapping("/save")
    public ResponseEntity<String> saveInquiry(@RequestBody AdminInquiryRequestDto inquiryDto) {

        //현재 로그인한 사용자 정보 가져오기
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();

        inquiryDto.setAdminId(userDetails.getUsername());
        inquiryDto.setAdminName(userDetails.getUserName());
        inquiryDto.setAdminPhoneNum(userDetails.getPhoneNum());

        inquiryService.saveInquiry(inquiryDto);

        return ResponseEntity.ok("문의 답변이 정상적으로 완료되었습니다.");
    }

    /* [기타접수] 카테고리 등록 */
    @PostMapping("/etc/save")
    public ResponseEntity<String> saveEtcInquiry(@RequestBody AdminEtcInquiryRequestDto adminEtcInquiryRequestDto) {

        inquiryService.saveEtcInquiry(adminEtcInquiryRequestDto);

        return ResponseEntity.ok("기타 접수 문의가 등록되었습니다.");
    }

    /* [기타접수] 카테고리 삭제 */
    @PostMapping("/etc/delete")
    public ResponseEntity<String> deleteEtcInquiry(@RequestBody AdminEtcInquiryRequestDto adminEtcInquiryRequestDto) {

        inquiryService.deleteEtcInquiry(adminEtcInquiryRequestDto);

        return ResponseEntity.ok("기타 접수 문의가 정상적으로 삭제되었습니다.");
    }


}
