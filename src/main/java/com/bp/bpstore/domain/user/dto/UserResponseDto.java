package com.bp.bpstore.domain.user.dto;

import com.bp.bpstore.domain.user.entity.UserEntity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserResponseDto {

    private String token;

    private Long userSeqNo;

    private String userId;

    private String userName;

    private String userPw;

    // private String password2;

    private Integer userCompId;

    private String hpTelNum;

    private String emailAddress;

    private String userLevel;

}
