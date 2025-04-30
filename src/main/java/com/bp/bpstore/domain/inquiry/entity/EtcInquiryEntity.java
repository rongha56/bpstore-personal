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
@Table(name = "TB_MESSAGE")
public class EtcInquiryEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "MESSAGEID")
    @Comment("비플스토어 기타접수 ID")
    private Long id;

    @Column(name = "CONTENT", columnDefinition = "TEXT")
    @Comment("내용")
    private String content;

    @Column(name = "SENDNO")
    @Comment("문의자(수신번호)")
    private String sendNo;

    @Column(name = "CRTIME")
    @Comment("등록날짜")
    private String createdAt;

    @Column(name = "DISCD", columnDefinition = "CHAR")
    @Comment("데이터 사용여부")
    private String discd;

    @Column(name = "data_yn", columnDefinition = "char(1) default 'N'")
    @Comment("데이터 사용여부")
    private String dataYn;

    @Column(name = "MESGTYPE")
    @Comment("메시지 타입")
    private Short mesgType;

    @Column(name = "RECVNO", length = 20)
    @Comment("수신번호")
    private String recvNo;

}
