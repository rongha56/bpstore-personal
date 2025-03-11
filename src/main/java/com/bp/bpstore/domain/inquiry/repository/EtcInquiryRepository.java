package com.bp.bpstore.domain.inquiry.repository;

import com.bp.bpstore.domain.inquiry.entity.EtcInquiryEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface EtcInquiryRepository extends JpaRepository<EtcInquiryEntity, Long>, JpaSpecificationExecutor<EtcInquiryEntity> {
}
