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
@Table(name = "tbl_inquiry")
@Comment("비플스토어 문의사항 테이블")
public class InquiryEntity {

    @Id
    @GeneratedValue
    @Column
    @Comment("비플스토어 문의 ID")
    private Long id;

    @Column
    @Comment("문의 종류 ID")
    private char inquiryCode;

    @Column
    @Comment("사업자 번호")
    private String businessNum;

    @Column
    @Comment("청구계정 번호")
    private String billingNum;

    @Column
    @Comment("고객명/상호명")
    private String customerName;

}
