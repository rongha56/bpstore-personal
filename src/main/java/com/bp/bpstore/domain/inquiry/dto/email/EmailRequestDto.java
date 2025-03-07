package com.bp.bpstore.domain.inquiry.dto.email;

import lombok.Builder;
import lombok.Data;

import java.util.Map;

@Data
@Builder
public class EmailRequestDto {
    private String to; //수신자 이메일
    private String subject; //메일 제목
    private String fileName; //이메일 템플릿 파일명
    private Map<String, Object> data; //이메일 본문에 전달할 데이터
}
