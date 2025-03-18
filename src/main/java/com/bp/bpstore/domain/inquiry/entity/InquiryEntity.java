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
@Table(name = "TBUSINESS")
public class InquiryEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idx")
    @Comment("비플스토어 문의 ID")
    private Long id;

    @Column(name = "bz_type", nullable = false)
    @Comment("문의 종류 ID")
    private String inquiryCode;

    @Column(name = "re", nullable = false)
    @Comment("재문의 여부")
    private String reInquiry;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "a_agentid", referencedColumnName = "AGENTID", insertable = false, updatable = false)
    @Comment("답변자")
    private UserEntity user;  // UserEntity와 연관 관계 설정

    @Column(name = "a_agentid")
    @Comment("답변자")
    private String adminId; // 기존 adminId 유지 (JoinColumn을 위해 필요)

    @Column(name = "b_num")
    @Comment("사업자 번호")
    private String businessNum;

    @Column(name = "name")
    @Comment("고객명/상호명")
    private String customerName;

    @Column(name = "c_num")
    @Comment("청구계정번호")
    private String billingNum;

    @Column(name = "tel")
    @Comment("전화번호&휴대폰번호")
    private String telNum;

    @Column(name = "zipcode")
    @Comment("우편번호")
    private String zipCode;

    @Column(name = "addr")
    @Comment("주소")
    private String addrCode;

    @Column(name = "detail_addr")
    @Comment("상세주소")
    private String addrCode2;

    @Column(name = "new_addr")
    @Comment("도로명주소")
    private String addrCode3;

    @Column(name = "r_num")
    @Comment("법인번호")
    private String corporateNum;

    @Column(name = "etc", columnDefinition = "TEXT")
    @Comment("기타 문의 내용")
    private String etcContent;

    @Column(name = "a_1")
    @Comment("인입 방식")
    private String leadYn;

    @Column(updatable = false)
    @Comment("등록자")
    private String createdBy;

    @Column(name = "agentid", updatable = false)
    @Comment("등록자 아이디")
    private String createdById;

    @Column
    @Comment("등록자 휴대폰 번호")
    private String phoneNum;

    @Column
    @Comment("등록자 이메일")
    private String email;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    @Comment("등록일")
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    @Comment("수정일")
    private LocalDateTime updatedAt;

    @Column(name = "a_avail_f_yn")
    @Comment("현장실사")
    private String sceneYn;

    @Column(name = "a_2")
    @Comment("건물독점")
    private String building;

    @Column(name = "a_3")
    @Comment("RN유무")
    private String rnYn;

    @Column(name = "a_4")
    @Comment("인입시 한전/타사전주")
    private String electric;

    @Column(name = "a_5")
    @Comment("건물내 가입자")
    private String inHouse;

    @Column(name = "a_etc", columnDefinition = "TEXT")
    @Comment("비고")
    private String answerEtc;

    @Column(name = "a_use_yn")
    @Comment("사전조회")
    private String useYn;

    @Column(name = "a_arpu")
    @Comment("ARPU")
    private String arpu;

    @Column(name = "a_sme")
    @Comment("SME(회선수)")
    private String smeLines;

    @Column(name = "a_phone")
    @Comment("전화(회선수)")
    private String phoneLines;

    @Column(name = "discd")
    @Comment("LG사용여부")
    private String lgYn;

    @Column(name = "answer_yn")
    @Comment("답변여부")
    private String answerYn;
}
