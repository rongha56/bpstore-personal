package com.bp.bpstore.domain.inquiry.controller;

import com.bp.bpstore.domain.inquiry.dto.InquiryRequestDto;
import com.bp.bpstore.domain.inquiry.dto.InquiryResponseDto;
import com.bp.bpstore.domain.inquiry.service.InquiryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;


@RestController
@RequiredArgsConstructor


@RequestMapping("/inquiries")
public class InquiryController {

    private final InquiryService inquiryService;

    @PostMapping
    public ResponseEntity<InquiryResponseDto> createInquiry(@Valid @RequestBody InquirgityRequestDto inquiryDto, BindingResult bindingResult) throws IOException {

        InquiryResponseDto dto = inquiryService.createInquiry(inquiryDto);

        return ResponseEntity.ok(dto);
    }

    @GetMapping("/list")
    public ResponseEntity<InquiryResponseDto> getInquiry(@RequestBody InquiryRequestDto inquiryDto) {

        //페이징

        //



        return null;
    }

}
