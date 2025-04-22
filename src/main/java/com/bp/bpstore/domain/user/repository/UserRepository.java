package com.bp.bpstore.domain.user.repository;

import com.bp.bpstore.domain.user.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface UserRepository extends JpaRepository<UserEntity, Long>, JpaSpecificationExecutor<UserEntity> {

    Optional<UserEntity> findByUserId(String userId);

    @Query("select u from UserEntity u join u.department d where u.userId = :userId and d.uniqueCode = :uniqueCode")
    Optional<UserEntity> findForLogin(String userId, String uniqueCode);

    Optional<UserEntity> findByHpTelNum(String hpTelNum);
}
