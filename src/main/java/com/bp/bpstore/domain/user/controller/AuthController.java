package com.bp.bpstore.domain.user.controller;

import com.bp.bpstore.domain.user.dto.UserRequestDto;
import com.bp.bpstore.domain.user.service.LoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuthController {
    private LoginService loginService;

    @PostMapping("/login")
    public ResponseEntity<String> login(@ResponseBody UserRequestDto userRequestDto) {

        return null;
    }

}







