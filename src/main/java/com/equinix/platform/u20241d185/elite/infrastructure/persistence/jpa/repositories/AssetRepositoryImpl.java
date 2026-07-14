package com.equinix.platform.u20241d185.elite.infrastructure.persistence.jpa.repositories;

import com.equinix.platform.u20241d185.elite.domain.model.agregates.Asset;
import com.equinix.platform.u20241d185.elite.domain.model.valueobjects.AssetTag;
import com.equinix.platform.u20241d185.elite.domain.repositories.AssetRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
/*@Component
public class AssetRepositoryImpl implements AssetRepository {

    private final JpaAssetRepository jpaAssetRepository;
    public AssetRepositoryImpl(JpaAssetRepository jpaAssetRepository){
        this.jpaAssetRepository = jpaAssetRepository;
    }
    @Override
    public Asset save(Asset asset){
        return jpaAssetRepository.save(asset);
    }
    @Override
    public List<Asset> saveAll(List<Asset> assets){
        return jpaAssetRepository.saveAll(assets);
    }
    @Override
    public Optional<Asset> findByAssetTag(AssetTag assetTag){
        return jpaAssetRepository.findByAssetTag(assetTag);
    }
    @Override
    public boolean existsByAssetTag(AssetTag assetTag){
        return jpaAssetRepository.existsByAssetTag(assetTag);
    }
    @Override
    public List<Asset> findAll(){
        return jpaAssetRepository.findAll();
    }
    @Override
    public long count(){
        return jpaAssetRepository.count();
    }
}*/
