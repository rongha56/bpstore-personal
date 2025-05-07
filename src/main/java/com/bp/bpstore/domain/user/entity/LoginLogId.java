package com.bp.bpstore.domain.user.entity;

import lombok.*;

import java.io.Serializable;
import java.util.Objects;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
public class LoginLogId implements Serializable {
    private String userId;
    private String accessDate;
}
