package com.bp.bpstore.domain.user.service;

import com.bp.bpstore.domain.user.dto.UserRequestDto;
import com.bp.bpstore.domain.user.dto.UserResponseDto;

public interface LoginService {
    UserResponseDto authenticate(UserRequestDto user);
}

