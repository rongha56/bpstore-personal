package com.bp.bpstore.domain.inquiry.service.impl;

import com.bp.bpstore.common.enums.InquiryType;
import com.bp.bpstore.common.util.DateUtil;
import com.bp.bpstore.common.util.EmailUtil;
import com.bp.bpstore.domain.inquiry.dto.*;
import com.bp.bpstore.domain.inquiry.dto.email.EmailRequestDto;
import com.bp.bpstore.domain.inquiry.entity.EtcInquiryEntity;
import com.bp.bpstore.domain.inquiry.entity.InquiryEntity;
import com.bp.bpstore.domain.inquiry.repository.EtcInquiryRepository;
import com.bp.bpstore.domain.inquiry.repository.InquiryRepository;
import com.bp.bpstore.domain.inquiry.service.InquiryService;
import com.bp.bpstore.domain.user.dto.UserResponseDto;
import com.bp.bpstore.domain.user.entity.UserEntity;
import com.bp.bpstore.domain.user.repository.UserRepository;
import io.micrometer.common.util.StringUtils;
import jakarta.mail.MessagingException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.logging.Log;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;
@Slf4j
@Service
@RequiredArgsConstructor
public class InquiryServiceImpl implements InquiryService {
    private final InquiryRepository inquiryRepo;
    private final EtcInquiryRepository etcInquiryRepo;
    private final UserRepository userRepo;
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

        //dataYn = Y
        spec = spec.and(
                (root, query, builder) -> builder.equal(root.get("dataYn"), "Y")
        );

        //본인 문의 글 확인
        if(!StringUtils.isEmpty(inquiryConditionDto.getSearchUserId())) {
            if (!"3".equals(String.valueOf(inquiryConditionDto.getSearchUserDeptId()))) {
                spec = spec.and(
                        (root, query, builder) -> builder.equal(root.get("createdById"), String.valueOf(inquiryConditionDto.getSearchUserId()))
                );
            }
        }
        //등록일
        if(!StringUtils.isEmpty(inquiryConditionDto.getSearchAtStart()) && !StringUtils.isEmpty(inquiryConditionDto.getSearchAtEnd())) {
            spec = spec.and((root, query, builder) -> builder.between(root.get("createdAt"),
                    dateUtil.
                            convertKSTStringToUTC(inquiryConditionDto.getSearchAtStart()+" 00:00:00", "yyyy-MM-dd HH:mm:ss"),
                    dateUtil.convertKSTStringToUTC(inquiryConditionDto.getSearchAtEnd()+" 23:59:59", "yyyy-MM-dd HH:mm:ss")));
        }
        //검색어
        if(!StringUtils.isEmpty(inquiryConditionDto.getSearchValue())) {
            String searchValue = "%" + inquiryConditionDto.getSearchValue() + "%";
            spec = spec.and((root, query, builder) ->
                    builder.or(
                            builder.like(root.get("businessNum"), searchValue),
                            builder.like(root.get("customerName"), searchValue),
                            builder.like(root.get("billingNum"), searchValue),
                            builder.like(root.get("telNum"), searchValue),
                            builder.like(root.get("addrCode"), searchValue),
                            builder.like(root.get("addrCode2"), searchValue),
                            builder.like(root.get("addrCode3"), searchValue),
                            builder.like(root.get("zipCode"), searchValue),
                            builder.like(root.get("corporateNum"), searchValue),
                            builder.like(root.get("etcContent"), searchValue),
                            builder.like(root.get("createdBy"), searchValue),
                            builder.like(root.get("answerEtc"), searchValue)
                    ));
        }
        //문의유형
        if(!StringUtils.isEmpty(inquiryConditionDto.getSearchType())) {
            spec = spec.and((root, query, builder)
                    -> builder.equal(root.get("inquiryCode"), inquiryConditionDto.getSearchType()));
        }
        //문의상태
        if(!StringUtils.isEmpty(inquiryConditionDto.getSearchStatus())) {
            spec = spec.and((root, query, builder)
                    -> builder.equal(root.get("answerYn"), inquiryConditionDto.getSearchStatus()));
        }
        //return inquiryRepo.findAll(spec, pageable).map(item -> modelMapper.map(item, InquiryResponseDto.class));
        return inquiryRepo.findAll(spec, pageable).map(item -> {
            InquiryResponseDto responseDto = modelMapper.map(item, InquiryResponseDto.class);
            if(item.getUser() != null) {
                responseDto.setUserDto(modelMapper.map(item.getUser(), UserResponseDto.class));
            }
            return responseDto;
        });
    }

    /* [기타접수] 문의 조회 */
    @Override
    public Page<AdminEtcInquiryResponseDto> getEtcInquiry(Pageable pageable, InquiryConditionDto inquiryConditionDto) {
        Specification<EtcInquiryEntity> spec = (root, query, criteriaBuilder) -> null;

        //discd = 0
        spec = spec.and(
                (root, query, builder) -> builder.equal(root.get("discd"), "0")
        );

        //dataYn = N
        spec = spec.and(
                (root, query, builder) -> builder.equal(root.get("dataYn"), "N")
        );

        //mesgType = 9
        spec = spec.and(
                (root, query, builder) -> builder.equal(root.get("mesgType"), 9)
        );

        // recvNo = '010233358248'
        spec = spec.and((root, query, builder) -> builder.equal(root.get("recvNo"), "010233358248"));

        return etcInquiryRepo.findAll(spec, pageable).map(item -> modelMapper.map(item, AdminEtcInquiryResponseDto.class));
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

        String title = "[비플스토어/" + inquiry.getAccessType() + "] " + InquiryType.valueOf("CODE_" + inquiry.getInquiryCode()).getDescription() + " 문의가 등록되었습니다. ("+inquiry.getCreatedBy()+")";

        EmailRequestDto emailRequestDto = EmailRequestDto.builder()
                .subject(title)
                .fileName("frontFormEmail")
                .data(inquiry)
                .to("rongha56@070uplus.com")
                .build();

        emailUtil.sendEmail(emailRequestDto);
    }

    // 관리자 //
    /* 문의 답변 등록 및 수정 */
    @Transactional
    @Override
    public InquiryResponseDto saveInquiry(AdminInquiryRequestDto dto) {
        InquiryEntity inquiry = inquiryRepo.findById(dto.getId())
                .orElseThrow(() -> new IllegalArgumentException("해당 ID의 문의가 존재하지 않습니다."));
        boolean isFirstAnswer = inquiry.getReInquiry() == null;

        //답변자 (관리자) 정보 셋팅
        UserEntity admin = userRepo.findByUserId(dto.getAdminId())
                .orElseThrow(() -> new RuntimeException("해당 관리자 ID를 찾을 수 없습니다."));

        // 문의 답변 등록 또는 수정
        inquiry.setUser(admin);
        inquiry.setAdminId(admin.getUserId());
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
        inquiry.setDataYn("Y");
        inquiry.setAnswerYn("Y"); // 답변 완료
        inquiry.setReInquiry(isFirstAnswer ? "N" : "Y");
        inquiry.setUpdatedAt(LocalDateTime.now());

        inquiryRepo.save(inquiry);

        InquiryResponseDto responseDto = modelMapper.map(inquiry, InquiryResponseDto.class);

        responseDto.setUserDto(modelMapper.map(admin, UserResponseDto.class));

        if(responseDto.getEmail() == null) {
            UserEntity sender = userRepo.findByHpTelNum(inquiry.getPhoneNum()).orElse(null);
            if(sender != null && sender.getEmailAddress() != null) {
                responseDto.setEmail(sender.getEmailAddress());
            } else {
                log.info("해당 전화번호에 일치하는 유저가 없거나, 이메일이 존재하지 않습니다.");
            }
        }
        if(responseDto.getEmail() != null) {
            try {
                sendClientNotification(responseDto);
            } catch (MessagingException e) {
                log.warn("이메일 전송 실패 : {}", e.getMessage());
            }
        } else {
            log.info("해당 유저의 이메일 정보를 찾을 수 없습니다.");
        }

        return responseDto;
    }
    /* Email 관련 로직 */
    private void sendClientNotification(InquiryResponseDto inquiry) throws MessagingException {

        String title = "[비플스토어] 문의주신 " + InquiryType.valueOf("CODE_" + inquiry.getInquiryCode()).getDescription() + " 내역의 답변입니다. (답변작성자 : "+inquiry.getUserDto().getUserName()+")";

        EmailRequestDto emailRequestDto = EmailRequestDto.builder()
                .subject(title)
                .fileName("adminFormEmail")
                .data(inquiry)
                .to("rongha56@070uplus.com")
                .build();

        emailUtil.sendEmail(emailRequestDto);

    }
    /* 기타접수 답변 등록 및 수정 */
    @Transactional
    @Override
    public void saveEtcInquiry(AdminEtcInquiryRequestDto dto) {

        EtcInquiryEntity etcInquiry= etcInquiryRepo.findById(dto.getId())
                .orElseThrow(() -> new IllegalArgumentException("해당 ID의 문의가 존재하지 않습니다."));

        // dataYn만 Y로 변경
        etcInquiry.setDataYn("Y");

        etcInquiryRepo.save(etcInquiry);

        InquiryEntity inquiry = InquiryEntity.builder()
                        .inquiryCode(dto.getInquiryCode())
                        .businessNum(dto.getBusinessNum())
                        .customerName(dto.getCustomerName())
                        .billingNum(dto.getBillingNum())
                        .phoneNum(dto.getSendNo())
                        .telNum(dto.getTelNum())
                        .zipCode(dto.getZipCode())
                        .addrCode(dto.getAddrCode())
                        .addrCode2(dto.getAddrCode2())
                        .addrCode3(dto.getAddrCode3())
                        .corporateNum(dto.getCorporateNum())
                        .etcContent(dto.getEtcContent())
                        .dataYn("Y")
                        .answerYn("N")
                        .build();

        inquiryRepo.save(inquiry);

    }
    /* 기타접수 삭제 */
    @Transactional
    @Override
    public void deleteEtcInquiry(AdminEtcInquiryRequestDto dto) {
        if(dto.getId() == null) {
            throw new IllegalArgumentException("삭제할 문의 ID가 없습니다.");
        }
        etcInquiryRepo.deleteById(dto.getId());
    }
}
