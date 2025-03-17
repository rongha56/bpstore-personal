package com.bp.bpstore.common.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum InquiryType {
    CODE_501("501", "재약정 ARPU 조회"),
    CODE_502("502", "LG 사용여부 조회"),
    CODE_503("503", "가용조회"),
    CODE_504("504", "고위험군 조회"),
    CODE_505("505", "기타문의");

    private final String code;
    private final String description;

}


