package com.bp.bpstore.domain.user.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Comment;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@IdClass(LoginLogId.class)
@Table(name = "TB_ACCESS_LOG")
public class LoginLogEntity {

    @Id
    @Column(length = 20, nullable = false)
    @Comment("사용자 ID")
    private String userId;

    @Id
    @Column(length = 15, nullable = false)
    @Comment("접근일시")
    private String accessDate;

    @Column(columnDefinition = "char(1)")
    @Comment("접근유형(1:일반 2:간편 3:제휴)")
    private String accessTy;

    @Column(length = 100)
    @Comment("접속 메모")
    private String connMemo;

    @Column(length = 20)
    @Comment("공용 접속 IP")
    private String publicConnIp;

    @Column(length = 20)
    @Comment("사설 접속 IP")
    private String privateConnIp;

    @Column(columnDefinition = "char(1)")
    @Comment("접속기기유형(1:PC 2:모바일 3:기타 4:BP_PC 5:BP_모바일)")
    private String connDevTy;

    @Column(length = 50)
    @Comment("브라우저 유형(기기정보/브라우저정보)")
    private String browserTy;
}
