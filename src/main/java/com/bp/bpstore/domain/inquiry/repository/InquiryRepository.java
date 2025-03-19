package com.bp.bpstore.domain.inquiry.repository;

import com.bp.bpstore.domain.inquiry.entity.InquiryEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.List;

public interface InquiryRepository extends JpaRepository<InquiryEntity, Long>, JpaSpecificationExecutor<InquiryEntity> {

    /*zipCode 기준 동일 이력*/
    long countByZipCode(String zipCode);

    /*zipCode 기준 가장 최근 문의*/
    List<InquiryEntity> findAllByZipCodeOrderByCreatedAtDesc(String zipCode);

    @EntityGraph(attributePaths = {"user"})  // user를 즉시 로딩하도록 설정
    Page<InquiryEntity> findAll(Specification<InquiryEntity> spec, Pageable pageable);

}
