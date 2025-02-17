package com.bp.bpstore.domain.user.service.impl;

import com.bp.bpstore.domain.user.dto.UserRequestDto;
import com.bp.bpstore.domain.user.dto.UserResponseDto;
import com.bp.bpstore.domain.user.entity.UserEntity;
import com.bp.bpstore.domain.user.repository.UserRepository;
import com.bp.bpstore.domain.user.service.UserDetailService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserDetailServiceImpl implements UserDetailService {
    private final UserRepository userRepository;
    private final ModelMapper modelMapper;

    @Override
    public UserResponseDto loadUserByUserName(UserRequestDto user) {
        UserEntity entity = userRepository.findByUserName(user.getUserName()).orElse(null);
        return entity == null ? UserResponseDto.builder().build() : modelMapper.map(entity, UserResponseDto.class);
    }
}
