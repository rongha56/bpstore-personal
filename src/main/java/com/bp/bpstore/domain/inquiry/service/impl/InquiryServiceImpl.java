package com.bp.bpstore.domain.inquiry.service.impl;

import com.bp.bpstore.common.util.DateUtil;
import com.bp.bpstore.common.util.EmailUtil;
import com.bp.bpstore.domain.inquiry.dto.Inquiry.InquiryConditionDto;
import com.bp.bpstore.domain.inquiry.dto.Inquiry.InquiryListResponseDto;
import com.bp.bpstore.domain.inquiry.dto.Inquiry.InquiryRequestDto;
import com.bp.bpstore.domain.inquiry.dto.Inquiry.InquiryResponseDto;
import com.bp.bpstore.domain.inquiry.dto.email.EmailRequestDto;
import com.bp.bpstore.domain.inquiry.entity.InquiryEntity;
import com.bp.bpstore.domain.inquiry.repository.InquiryRepository;
import com.bp.bpstore.domain.inquiry.service.InquiryService;
import io.micrometer.common.util.StringUtils;
import jakarta.mail.MessagingException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class InquiryServiceImpl implements InquiryService {
    private final InquiryRepository inquiryRepo;
    private final ModelMapper modelMapper;
    private final DateUtil dateUtil;
    private final EmailUtil emailUtil;

    /* 문의 등록 */
    @Transactional
    @Override
    public InquiryResponseDto createInquiry(InquiryRequestDto inquiryDto) throws IOException, MessagingException {

        InquiryEntity entity = inquiryRepo.save(modelMapper.map(inquiryDto, InquiryEntity.class));

        InquiryResponseDto responseDto = modelMapper.map(entity, InquiryResponseDto.class);

        sendAdminNotification(responseDto);

        return responseDto;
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
                    dateUtil.getStringToLocalDateTime(inquiryConditionDto.getSearchAtEnd()+" 23:59:59", "yyyy-MM-dd HH:mm:ss")));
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

    /* Email 관련 로직 */
    private void sendAdminNotification(InquiryResponseDto inquiry) throws MessagingException {
        String adminEmail = "rongha56@gmail.com";

        EmailRequestDto emailRequestDto = EmailRequestDto.builder()
                .to(adminEmail)
                .fileName("adminFormEmail")
                .build();

        emailUtil.sendEmail(emailRequestDto);
    }
}
