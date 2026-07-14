package com.equinix.platform.u20241d185.monitoring.infrastructure.acl;

import com.equinix.platform.u20241d185.elite.domain.model.valueobjects.AssetTag;
import com.equinix.platform.u20241d185.elite.domain.repositories.AssetRepository;
import com.equinix.platform.u20241d185.monitoring.infrastructure.services.ExternalAssetContextFacade;
import org.springframework.stereotype.Component;

@Component
public class ExternalAssetContextFacadeImpl implements ExternalAssetContextFacade {

    private final AssetRepository assetRepository;
    public  ExternalAssetContextFacadeImpl(AssetRepository assetRepository){
        this.assetRepository = assetRepository;
    }

    @Override
    public boolean existByAssetTag(String assetTag){
        try {
            var tag = new AssetTag(assetTag);
            return assetRepository.existsByAssetTag(tag);
        } catch (IllegalArgumentException e){
            return false;
        }
    }
}
