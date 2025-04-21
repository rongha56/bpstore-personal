package com.bp.bpstore.domain.user.service.impl;

import com.bp.bpstore.common.security.JwtUtil;
import com.bp.bpstore.domain.user.dto.UserRequestDto;
import com.bp.bpstore.domain.user.dto.UserResponseDto;
import com.bp.bpstore.domain.user.entity.UserEntity;
import com.bp.bpstore.domain.user.repository.UserRepository;
import com.bp.bpstore.domain.user.service.LoginService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

/*비밀번호 검증 & JWT 발급*/
@Slf4j
@Service
@RequiredArgsConstructor
public class LoninServiceImpl implements LoginService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;


    public UserResponseDto authenticate(UserRequestDto userRequestDto) {
        UserEntity user = userRepository.findForLogin(userRequestDto.getUserId(), userRequestDto.getUserUniqueCode())
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        if(!passwordEncoder.matches(user.getUserPw(), passwordEncoder.encode(userRequestDto.getUserPw()))) {
            throw new BadCredentialsException("Invalid password");
        }

        String token = jwtUtil.generateToken(user);

        return UserResponseDto.builder()
                .token(token)
                .userSeqNo(user.getUserSeqNo())
                .userId(user.getUserId())
                .userName(user.getUserName())
                .userCompId(user.getUserCompId())
                .hpTelNum(user.getHpTelNum())
                .emailAddress(user.getEmailAddress())
                .userLevel(user.getUserLevel())
                .build();
    }
}
