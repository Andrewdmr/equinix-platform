package com.equinix.platform.u20241d185.elite.interfaces.rest.transform;

import com.equinix.platform.u20241d185.elite.domain.model.agregates.Asset;
import com.equinix.platform.u20241d185.elite.interfaces.rest.resources.AssetResource;

public class AssetResourceFromEntityAssembler {
    public static AssetResource toResourceFromEntity(Asset entity){
        return new AssetResource(
                entity.getId(),
                entity.getAssetTag().value(),
                entity.getRoomId(),
                entity.getPreferredTemperature()
        );
    }
}
