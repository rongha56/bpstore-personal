package com.bp.bpstore.domain.user.service;

import com.bp.bpstore.domain.user.dto.UserRequestDto;
import com.bp.bpstore.domain.user.dto.UserResponseDto;

public interface UserDetailService {

    UserResponseDto loadUserByUserName(UserRequestDto user);

}
