package com.bp.bpstore.domain.inquiry.service.impl;

import com.bp.bpstore.common.util.DateUtil;
import com.bp.bpstore.common.util.EmailUtil;
import com.bp.bpstore.domain.inquiry.dto.Inquiry.*;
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
import java.time.LocalDateTime;
import java.util.List;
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

        sendAdminNotification(responseDto, "fggggfgdfg@naver.com");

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
    private void sendAdminNotification(InquiryResponseDto inquiry, String dynamicFrom) throws MessagingException {

        if (dynamicFrom == null || dynamicFrom.isEmpty()) {
            throw new IllegalArgumentException("수신자 이메일이 설정되지 않았습니다.");
        }
        EmailRequestDto emailRequestDto = EmailRequestDto.builder()
                .from(dynamicFrom)
                .subject("비플 스토어 문의 답변 알림")
                .fileName("adminFormEmail")
                .build();

        emailUtil.sendEmail(emailRequestDto);
    }

    // 관리자 //

    /* 문의 등록 및 수정 */
    @Transactional
    @Override
    public void saveInquiry(AdminInquiryRequestDto dto) {
        InquiryEntity inquiry = inquiryRepo.findById(dto.getId())
                .orElseThrow(() -> new IllegalArgumentException("해당 ID의 문의가 존재하지 않습니다."));

        if("N".equals(inquiry.getAnswerYn()) || dto.getAnswerYn() == null) {
            //답변 없으면 create
            inquiry.setAdminId(dto.getAdminId());
            inquiry.setSceneYn(dto.getSceneYn());
            inquiry.setLeadYn(dto.getLeadYn());
            inquiry.setBuilding(dto.getBuilding());
            inquiry.setRnYn(dto.getRnYn());
            inquiry.setElectric(dto.getElectric());
            inquiry.setInHouse(dto.getInHouse());
            inquiry.setAnswerEtc(dto.getAnswerEtc());
            inquiry.setUseYn(dto.getUseYn());
            inquiry.setArpu(dto.getArpu());
            inquiry.setSmeLines(dto.getSmeLines());
            inquiry.setPhoneLines(dto.getPhoneLines());
            inquiry.setLgYn(dto.getLgYn());
            inquiry.setAnswerYn("Y"); // 답변 완료
            //inquiry.setUpdatedBy("admin"); // TODO: 현재 로그인한 사용자 ID 적용 필요
            //inquiry.setUpdatedById("admin_id");
            inquiry.setUpdatedAt(LocalDateTime.now());
        } else {
            //답변 있으면 update
            inquiry.setSceneYn(dto.getSceneYn());
            inquiry.setLeadYn(dto.getLeadYn());
            inquiry.setBuilding(dto.getBuilding());
            inquiry.setRnYn(dto.getRnYn());
            inquiry.setElectric(dto.getElectric());
            inquiry.setInHouse(dto.getInHouse());
            inquiry.setAnswerEtc(dto.getAnswerEtc());
            inquiry.setUseYn(dto.getUseYn());
            inquiry.setArpu(dto.getArpu());
            inquiry.setSmeLines(dto.getSmeLines());
            inquiry.setPhoneLines(dto.getPhoneLines());
            inquiry.setLgYn(dto.getLgYn());
            //inquiry.setUpdatedBy("admin"); // TODO: 현재 로그인한 사용자 ID 적용 필요
            //inquiry.setUpdatedById("admin_id");
            inquiry.setUpdatedAt(LocalDateTime.now());
        }

        inquiryRepo.save(inquiry);

    }










}
