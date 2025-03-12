package com.bp.bpstore.domain.inquiry.dto.Inquiry;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AdminInquiryRequestDto {

    private Long id;

    private String inquiryCode;

    private String leadYn;

    private String adminId;

    private String sceneYn;

    private String building;

    private String rnYn;

    private String electric;

    private String inHouse;

    private String answerEtc;

    private String useYn;

    private String arpu;

    private String smeLines;

    private String phoneLines;

    private String lgYn;

    private String answerYn;
}
