package com.bp.bpstore.domain.user.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserRequestDto {

    private Long userSeqNo;

    private String userUniqueCode;

    private String userId;

    private String userName;

    private String userPw;

    private String hpTelNum;

    private String connDevTy; // 4: BP_PC, 5: BP_모바일

}
