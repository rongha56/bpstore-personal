package com.bp.bpstore.domain.user.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserRequestDto {

    private Long id;

    private String userId;

    private String password;

    private String userName;

    private String phoneNum;

}
