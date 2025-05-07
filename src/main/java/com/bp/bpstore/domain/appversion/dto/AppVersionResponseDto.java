package com.bp.bpstore.domain.appversion.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AppVersionResponseDto {

    private Long id;

    private Short projectTy;

    private String platform;

    private String version;

    private String useFlag;

    private String content;

    private String createdById;

    private LocalDateTime createdAt;

    private String updatedById;

    private LocalDateTime updatedAt;
}
