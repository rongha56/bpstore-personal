package com.bp.bpstore.domain.appversion.controller;

import com.bp.bpstore.domain.appversion.dto.AppVersionRequestDto;
import com.bp.bpstore.domain.appversion.dto.AppVersionResponseDto;
import com.bp.bpstore.domain.appversion.service.AppVersionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/appversion")
public class AppVersionController {

    private final AppVersionService appVersionService;

    @GetMapping
    public ResponseEntity<AppVersionResponseDto> getAppVersions(AppVersionRequestDto appVersionRequestDto) {
        AppVersionResponseDto appVersion = appVersionService.getLatestVersion();
        return ResponseEntity.ok(appVersion);
    }
}
