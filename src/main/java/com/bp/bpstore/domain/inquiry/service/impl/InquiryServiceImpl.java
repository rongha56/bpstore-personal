package com.bp.bpstore.domain.inquiry.service.impl;

import com.bp.bpstore.common.util.DateUtil;
import com.bp.bpstore.domain.inquiry.dto.InquiryConditionDto;
import com.bp.bpstore.domain.inquiry.dto.InquiryListResponseDto;
import com.bp.bpstore.domain.inquiry.dto.InquiryRequestDto;
import com.bp.bpstore.domain.inquiry.dto.InquiryResponseDto;
import com.bp.bpstore.domain.inquiry.entity.InquiryEntity;
import com.bp.bpstore.domain.inquiry.repository.InquiryRepository;
import com.bp.bpstore.domain.inquiry.service.InquiryService;
import io.micrometer.common.util.StringUtils;
import jakarta.persistence.criteria.Root;
import lombok.RequiredArgsConstructor;
import org.modelmapper.Condition;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class InquiryServiceImpl implements InquiryService {
    private final InquiryRepository inquiryRepo;
    private final ModelMapper modelMapper;
    private final DateUtil dateUtil;

    /* 문의 등록 */
    @Override
    public InquiryResponseDto createInquiry(InquiryRequestDto inquiryDto) throws IOException {

        InquiryEntity entity = inquiryRepo.save(modelMapper.map(inquiryDto, InquiryEntity.class));

        return modelMapper.map(entity, InquiryResponseDto.class);

    }

    /* 문의 조회 */
    @Override
    public Page<InquiryResponseDto> getInquiry(Pageable pageable, InquiryConditionDto inquiryConditionDto) {
        Specification<InquiryEntity> spec = (root, query, criteriaBuilder) -> null;
        //본인 문의 글 확인
        if(!StringUtils.isEmpty(inquiryConditionDto.getSearchUserId())) {
            spec = spec.and(
                    (root, query, builder) -> builder.equal(root.get("createdById"), String.valueOf(inquiryConditionDto.getSearchUserId()))
            );
        }
        //등록일
        if(!StringUtils.isEmpty(inquiryConditionDto.getSearchAtStart()) && !StringUtils.isEmpty(inquiryConditionDto.getSearchAtEnd())) {
            spec = spec.and((root, query, builder) -> builder.between(root.get("createdAt"),
                    dateUtil.getStringToLocalDateTime(inquiryConditionDto.getSearchAtStart()+" 00:00:00", "yyyy-MM-dd HH:mm:ss"),
                    dateUtil.getStringToLocalDateTime(inquiryConditionDto.getSearchAtEnd()+" 00:00:00", "yyyy-MM-dd HH:mm:ss")));
        }

        return inquiryRepo.findAll(spec, pageable).map(item -> modelMapper.map(item, InquiryResponseDto.class));
    }

    @Override
    public InquiryListResponseDto getInquiryByZipCode(String zipCode) {
        /* zipCode로 모든 데이터 가져오기 */
        List<InquiryResponseDto> inquiries = inquiryRepo.findAllByZipCodeOrderByCreatedAtDesc(zipCode)
                .stream()
                .map(entity -> modelMapper.map(entity, InquiryResponseDto.class))
                .collect(Collectors.toList());

        long totalCount = inquiryRepo.countByZipCode(zipCode);

        return new InquiryListResponseDto(inquiries, totalCount);

    }
}
