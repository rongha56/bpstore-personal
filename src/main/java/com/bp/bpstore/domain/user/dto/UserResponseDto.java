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

    private Long id;

    private String userId;

    private String userName;

    private String password;

    private String password2;

    private String phoneNum;

    private String email;

    private String userYn;

    private String role;

}
