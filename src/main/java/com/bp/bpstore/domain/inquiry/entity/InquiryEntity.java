package com.bp.bpstore.domain.inquiry.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Comment;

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

    @Column(name = "bz_type")
    @Comment("문의 종류 ID")
    private String inquiryCode;

    @Column(name = "re")
    @Comment("재문의 여부")
    private String reInquiry;
    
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

    @Column(name = "etc")
    @Comment("기타 문의 내용")
    private String etcContent;
}
