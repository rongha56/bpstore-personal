package com.bp.bpstore.domain.appversion.service.impl;

import com.bp.bpstore.domain.appversion.dto.AppVersionResponseDto;
import com.bp.bpstore.domain.appversion.entity.AppVersionEntity;
import com.bp.bpstore.domain.appversion.repository.AppVersionRepository;
import com.bp.bpstore.domain.appversion.service.AppVersionService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AppVersionServiceImpl implements AppVersionService {

    private final AppVersionRepository appVersionRepository;
    private final ModelMapper modelMapper;

    @Override
    public AppVersionResponseDto getLatestVersion() {

        AppVersionEntity latest = appVersionRepository.findTopByUseFlagOrderByCreatedAtDesc("Y")
                .orElseThrow(()-> new RuntimeException("사용 가능한 앱 버전이 존재하지 않습니다."));

        return modelMapper.map(latest, AppVersionResponseDto.class);
    }

}

