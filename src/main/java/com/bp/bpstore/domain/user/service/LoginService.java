package com.bp.bpstore.domain.user.service;

import com.bp.bpstore.domain.user.dto.UserRequestDto;
import org.springframework.stereotype.Service;

public interface LoginService {
    String authenticate(UserRequestDto user);
}

