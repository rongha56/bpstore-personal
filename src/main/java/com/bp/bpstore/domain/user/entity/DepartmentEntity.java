package com.bp.bpstore.domain.user.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "TB_DEPT")
public class DepartmentEntity {

    @Id
    @Column(name = "deptId")
    private Integer deptId;

    @Column(name = "deptName")
    private String deptName;

    @Column(name = "uniqueCode")
    private String uniqueCode;
}
