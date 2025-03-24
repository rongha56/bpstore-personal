package com.bp.bpstore.domain.inquiry.controller;

import com.bp.bpstore.common.security.CustomUserDetails;
import com.bp.bpstore.domain.inquiry.dto.InquiryConditionDto;
import com.bp.bpstore.domain.inquiry.dto.InquiryListResponseDto;
import com.bp.bpstore.domain.inquiry.dto.InquiryRequestDto;
import com.bp.bpstore.domain.inquiry.dto.InquiryResponseDto;
import com.bp.bpstore.domain.inquiry.service.InquiryService;
import jakarta.mail.MessagingException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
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

        //현재 로그인한 사용자 정보 가져오기
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();

        inquiryDto.setCreatedById(userDetails.getUsername());
        inquiryDto.setCreatedBy(userDetails.getUserName());
        inquiryDto.setPhoneNum(userDetails.getPhoneNum());
        inquiryDto.setEmail(userDetails.getEmail());

        InquiryResponseDto dto = inquiryService.createInquiry(inquiryDto);

        System.out.println("getUserId : "+dto.getCreatedById());
        System.out.println("getUserName : "+dto.getCreatedBy());
        System.out.println("getPhoneNum : "+dto.getPhoneNum());

        return ResponseEntity.ok(dto);
    }



    @GetMapping("/list")
    public ResponseEntity<Page<InquiryResponseDto>> getInquiry(@ModelAttribute InquiryConditionDto inquiryConditionDto) {

        //페이징
        Pageable pageable = PageRequest.of(
                inquiryConditionDto.getPage() != null ? inquiryConditionDto.getPage() : 0,
                inquiryConditionDto.getSize() != null ? inquiryConditionDto.getSize() : 5,
                Sort.by(Sort.Order.desc("createdAt"))
        );
        //User정보
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();

        inquiryConditionDto.setSearchUserId(userDetails.getUsername());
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
