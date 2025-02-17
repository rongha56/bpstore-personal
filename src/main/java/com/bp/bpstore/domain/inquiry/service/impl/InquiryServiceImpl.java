package com.bp.bpstore.domain.inquiry.service.impl;

import com.bp.bpstore.domain.inquiry.dto.InquiryRequestDto;
import com.bp.bpstore.domain.inquiry.dto.InquiryResponseDto;
import com.bp.bpstore.domain.inquiry.entity.InquiryEntity;
import com.bp.bpstore.domain.inquiry.repository.InquiryRepository;
import com.bp.bpstore.domain.inquiry.service.InquiryService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.io.IOException;

@Service
@RequiredArgsConstructor
public class InquiryServiceImpl implements InquiryService {
    private final InquiryRepository inquiryRepo;
    private final ModelMapper modelMapper;

    @Override
    public InquiryResponseDto createInquiry(InquiryRequestDto inquiryDto) throws IOException {

        InquiryEntity entity = inquiryRepo.save(modelMapper.map(inquiryDto, InquiryEntity.class));

        return modelMapper.map(entity, InquiryResponseDto.class);

    }
}
