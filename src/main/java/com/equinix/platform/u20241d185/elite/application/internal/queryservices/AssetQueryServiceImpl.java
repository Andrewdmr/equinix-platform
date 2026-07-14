package com.equinix.platform.u20241d185.elite.application.internal.queryservices;

import com.equinix.platform.u20241d185.elite.domain.model.agregates.Asset;
import com.equinix.platform.u20241d185.elite.domain.model.queries.GetAllAssetsQuery;
import com.equinix.platform.u20241d185.elite.domain.repositories.AssetRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AssetQueryServiceImpl {
    private final AssetRepository assetRepository;

    public AssetQueryServiceImpl(AssetRepository assetRepository){
        this.assetRepository = assetRepository;
    }

    public List<Asset> handle(GetAllAssetsQuery query){
        return assetRepository.findAll();
    }


}
