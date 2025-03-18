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
@Table(name = "TAGENTACCOUNT")
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "AGENTSEQ")
    private Long id;

    @Column(name = "AGENTID", unique = true, nullable = false)
    @Comment("회원 아이디")
    private String userId;

    @Column(name = "AGENTNAME")
    @Comment("회원명")
    private String userName;

    @Column(name = "PASSWD")
    @Comment("비밀번호")
    private String password;

    @Column(name = "PASSWD2", columnDefinition = "BLOB")
    @Comment("암호화 비밀번호")
    private byte[] password2;

    @Column(name = "CELLPHONE")
    @Comment("핸드폰 번호")
    private String phoneNum;

    @Column(name = "EMAIL")
    @Comment("이메일")
    private String email;

    @Column(name = "BZ_YN")
    @Comment("비플스토어 회원 구분") //Y:비플 회원
    private String userYn;

    @Column(name = "BZLEVEL")
    @Comment("비플스토어 권한")//100:관리자 200:그 외
    private String role;
}
