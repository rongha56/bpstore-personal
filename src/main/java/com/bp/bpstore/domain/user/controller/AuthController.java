package com.bp.bpstore.domain.user.controller;

import com.bp.bpstore.domain.user.dto.UserRequestDto;
import com.bp.bpstore.domain.user.service.LoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
/*로그인 요청 처리*/
@RestController
public class AuthController {
    @Autowired
    private LoginService loginService;

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody UserRequestDto userRequestDto) {
        String token = loginService.authenticate(userRequestDto);
        return ResponseEntity.ok(token);
    }

}







