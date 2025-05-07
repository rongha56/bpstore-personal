package com.bp.bpstore.domain.appversion.service;

import com.bp.bpstore.domain.appversion.dto.AppVersionResponseDto;

public interface AppVersionService {
    AppVersionResponseDto getLatestVersion();
}
