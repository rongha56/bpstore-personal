package com.bp.bpstore.domain.inquiry.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class InquiryConditionDto {

    private String searchUserId;

    private Integer searchUserDeptId;

    private String searchAtStart;

    private String searchAtEnd;

    private String searchValue;

    private String searchType;

    private String searchStatus;

    private Integer page;

    private Integer size;

    private Integer etcPage;

    private Integer etcSize;

    private List<Long> itemIds;
}
