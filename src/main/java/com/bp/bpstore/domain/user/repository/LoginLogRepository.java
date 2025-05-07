package com.bp.bpstore.domain.user.repository;

import com.bp.bpstore.domain.user.entity.LoginLogEntity;
import com.bp.bpstore.domain.user.entity.LoginLogId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LoginLogRepository extends JpaRepository<LoginLogEntity, LoginLogId> {
}
