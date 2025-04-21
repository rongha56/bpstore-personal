package com.bp.bpstore.domain.user.service.impl;

import com.bp.bpstore.common.security.CustomUserDetails;
import com.bp.bpstore.domain.user.dto.UserRequestDto;
import com.bp.bpstore.domain.user.dto.UserResponseDto;
import com.bp.bpstore.domain.user.entity.UserEntity;
import com.bp.bpstore.domain.user.repository.UserRepository;
import com.bp.bpstore.domain.user.service.UserDetailService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
@Slf4j
@Service
@RequiredArgsConstructor
public class UserDetailServiceImpl implements UserDetailService {
    private final UserRepository userRepository;
    private final ModelMapper modelMapper;

    @Override
    public UserDetails loadUserByUsername(String userId) throws UsernameNotFoundException {
        UserEntity user = userRepository.findByUserId(userId)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
        return new CustomUserDetails(user);
    }
}