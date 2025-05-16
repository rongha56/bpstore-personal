package com.bp.bpstore.domain.inquiry.entity;

import com.bp.bpstore.domain.user.entity.UserEntity;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Comment;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "TB_INQUIRY")
public class InquiryEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idx")
    @Comment("비플스토어 문의 ID")
    private Long id;

    @Column(nullable = false)
    @Comment("문의 종류 ID")
    private String inquiryCode;

    @Column
    @Comment("재문의 여부")
    private String reInquiry;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "userSeqNo", referencedColumnName = "userSeqNo", insertable = true, updatable = true)
    @Comment("답변자")
    private UserEntity user;

    @Column
    @Comment("답변자 ID")
    private String adminId;

    @Column
    @Comment("사업자 번호")
    private String businessNum;

    @Column
    @Comment("고객명/상호명")
    private String customerName;

    @Column
    @Comment("청구계정번호")
    private String billingNum;

    @Column
    @Comment("전화번호&휴대폰번호")
    private String telNum;

    @Column
    @Comment("우편번호")
    private String zipCode;

    @Column
    @Comment("주소")
    private String addrCode;

    @Column
    @Comment("상세주소")
    private String addrCode2;

    @Column
    @Comment("도로명주소")
    private String addrCode3;

    @Column
    @Comment("법인번호")
    private String corporateNum;

    @Column
    @Comment("기타 문의 내용")
    private String etcContent;

    @Column
    @Comment("인입 방식")
    private String leadYn;

    @Column(updatable = false)
    @Comment("등록자")
    private String createdBy;

    @Column(updatable = false)
    @Comment("등록자 아이디")
    private String createdById;

    @Column
    @Comment("등록자 휴대폰 번호")
    private String phoneNum;

    @Column
    @Comment("등록자 이메일")
    private String email;

    @CreationTimestamp
    @Column(updatable = false)
    @Comment("등록일")
    private LocalDateTime createdAt;

    @Column
    @Comment("수정일")
    private LocalDateTime updatedAt;

    @Column
    @Comment("현장실사")
    private String sceneYn;

    @Column
    @Comment("건물독점")
    private String building;

    @Column
    @Comment("RN유무")
    private String rnYn;

    @Column
    @Comment("인입시 한전/타사전주")
    private String electric;

    @Column
    @Comment("건물내 가입자")
    private String inHouse;

    @Column(columnDefinition = "TEXT")
    @Comment("비고")
    private String answerEtc;

    @Column
    @Comment("사전조회/LG사용여부")
    private String useYn;

    @Column
    @Comment("ARPU")
    private String arpu;

    @Column
    @Comment("SME(회선수)")
    private String smeLines;

    @Column
    @Comment("전화(회선수)")
    private String phoneLines;

    @Column
    @Comment("WEB/APP 구분")
    private String accessType;

    @Column(nullable = false)
    @Comment("사용여부")
    private String dataYn;

    @Column(nullable = false)
    @Comment("답변여부")
    private String answerYn;
}
