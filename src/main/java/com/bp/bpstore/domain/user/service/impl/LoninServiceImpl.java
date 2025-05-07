package com.bp.bpstore.domain.user.service.impl;

import com.bp.bpstore.common.security.JwtUtil;
import com.bp.bpstore.domain.user.dto.UserRequestDto;
import com.bp.bpstore.domain.user.dto.UserResponseDto;
import com.bp.bpstore.domain.user.entity.LoginLogEntity;
import com.bp.bpstore.domain.user.entity.UserEntity;
import com.bp.bpstore.domain.user.repository.LoginLogRepository;
import com.bp.bpstore.domain.user.repository.UserRepository;
import com.bp.bpstore.domain.user.service.LoginService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

/*비밀번호 검증 & JWT 발급*/
@Slf4j
@Service
@RequiredArgsConstructor
public class LoninServiceImpl implements LoginService {
    private final UserRepository userRepository;
    private final LoginLogRepository loginLogRepository;
    private final HttpServletRequest request;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;


    public UserResponseDto authenticate(UserRequestDto userRequestDto) {

        UserEntity user = userRepository.findForLogin(userRequestDto.getUserId(), userRequestDto.getUserUniqueCode())
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        if(!passwordEncoder.matches(user.getUserPw(), passwordEncoder.encode(userRequestDto.getUserPw()))) {
            throw new BadCredentialsException("Invalid password");
        }

        String token = jwtUtil.generateToken(user);

        String now = ZonedDateTime.now(ZoneId.of("Asia/Seoul"))
                .format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));

        String userAgent = request.getHeader("User-Agent");
        String browserTy = (userAgent == null) ? "기타"
                : userAgent.toLowerCase().contains("okhttp") ? "모바일"
                : userAgent.contains("iPhone") || userAgent.contains("Android") || userAgent.contains("Mobile") ? "모바일"
                : userAgent.contains("Edge") ? "Edge"
                : userAgent.contains("Chrome") ? "Chrome"
                : "기타";

        LoginLogEntity log = LoginLogEntity.builder()
                .userId(user.getUserId())
                .accessDate(now)
                .accessTy(userRequestDto.getAccessTy())
                .publicConnIp(request.getRemoteAddr())
                .connDevTy(userRequestDto.getConnDevTy())
                .browserTy(browserTy)
                .build();

        loginLogRepository.save(log);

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
