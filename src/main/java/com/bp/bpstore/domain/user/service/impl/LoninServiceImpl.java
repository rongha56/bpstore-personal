package com.bp.bpstore.domain.user.service.impl;

import com.bp.bpstore.common.util.JwtUtil;
import com.bp.bpstore.domain.user.dto.UserRequestDto;
import com.bp.bpstore.domain.user.dto.UserResponseDto;
import com.bp.bpstore.domain.user.entity.UserEntity;
import com.bp.bpstore.domain.user.repository.UserRepository;
import com.bp.bpstore.domain.user.service.LoginService;
import com.bp.bpstore.domain.user.service.UserDetailService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class LoninServiceImpl implements LoginService {
    private final UserDetailService userDetailService;
    private final UserRepository userRepository;

    @Autowired
    private JwtUtil jwtUtil;

    public String authenticate(UserRequestDto userRequestDto) {

        //유저 정보 조회
        UserResponseDto user = userDetailService.loadUserByUserName(userRequestDto);

        if(user.getUserName() != null && user.getPassword().equals(userRequestDto.getPassword())) {
            return jwtUtil.generateToken(user.getUserName());
        }

        throw new RuntimeException("Invalid username or password");
    }
}
