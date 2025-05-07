package com.bp.bpstore.domain.appversion.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Comment;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "TB_APP_VERSION")
public class AppVersionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Comment("프로젝트 구분 (1=비플스토어)")
    private Short projectTy;

    @Comment("플랫폼 (Android/iOS)")
    private String platform;

    @Comment("앱 버전 (예: 1.0.1)")
    private String version;

    @Column(length = 1)
    @Comment("사용 여부 (Y/N)")
    private String useFlag;

    @Lob
    @Comment("업데이트 안내 문구")
    private String content;

    @Comment("등록자 ID")
    private String createdById;

    @CreationTimestamp
    @Column(updatable = false)
    @Comment("등록일시")
    private LocalDateTime createdAt;

    @Comment("수정자 ID")
    private String updatedById;

    @Comment("수정일시")
    private LocalDateTime updatedAt;
}
