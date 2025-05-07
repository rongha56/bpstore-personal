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
@Table(name = "TB_USER")
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "userSeqNo")
    private Long userSeqNo;

    @Column //(unique = true, nullable = false)
    @Comment("사용자 ID")
    private String userId;

    @Column
    @Comment("사용자 비밀번호")
    private String userPw;

    @Column
    @Comment("사용자명")
    private String userName;

    //읽기 전용 관계 매핑용
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "userCompId", referencedColumnName = "deptId", insertable = false, updatable = false)
    private DepartmentEntity department;

    @Column(name = "userCompId")
    @Comment("사용자회사ID")
    private Integer userCompId;

    @Column(name = "userDeptId")
    @Comment("사용자조직ID")
    private Integer userDeptId;

    @Column
    @Comment("핸드폰 번호")
    private String hpTelNum;

    @Column
    @Comment("이메일")
    private String emailAddress;

    @Column(columnDefinition = "CHAR(1)")
    @Comment("사용자등급 0:일반사용자 1:관리자")
    private String userLevel;

}
