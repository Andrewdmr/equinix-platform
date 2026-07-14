package com.equinix.platform.u20241d185.elite.infrastructure.persistence.jpa.repositories;

import com.equinix.platform.u20241d185.elite.domain.model.agregates.Asset;
import com.equinix.platform.u20241d185.elite.domain.model.valueobjects.AssetTag;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface JpaAssetRepository extends JpaRepository<Asset, Long> {
    Optional<Asset> findByAssetTag(AssetTag assetTag);
    boolean existsByAssetTag(AssetTag assetTag);
}
