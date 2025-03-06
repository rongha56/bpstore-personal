package com.bp.bpstore.domain.inquiry.repository;

import com.bp.bpstore.domain.inquiry.dto.InquiryResponseDto;
import com.bp.bpstore.domain.inquiry.entity.InquiryEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.List;
import java.util.Optional;

public interface InquiryRepository extends JpaRepository<InquiryEntity, Long>, JpaSpecificationExecutor<InquiryEntity> {

    /*zipCode 기준 동일 이력*/
    long countByZipCode(String zipCode);

    /*zipCode 기준 가장 최근 문의*/
    List<InquiryEntity> findAllByZipCodeOrderByCreatedAtDesc(String zipCode);

}
