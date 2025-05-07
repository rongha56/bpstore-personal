package com.bp.bpstore.domain.appversion.repository;

import com.bp.bpstore.domain.appversion.entity.AppVersionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AppVersionRepository extends JpaRepository<AppVersionEntity, Long> {

    Optional<AppVersionEntity> findTopByUseFlagOrderByCreatedAtDesc(String useFlag);
}
