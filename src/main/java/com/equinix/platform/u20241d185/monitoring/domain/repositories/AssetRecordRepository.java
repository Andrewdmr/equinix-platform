package com.equinix.platform.u20241d185.monitoring.domain.repositories;

import com.equinix.platform.u20241d185.monitoring.domain.model.agregates.AssetRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AssetRecordRepository extends JpaRepository<AssetRecord, Long> {


}
