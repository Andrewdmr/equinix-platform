package com.equinix.platform.u20241d185.monitoring.interfaces.rest.transform;

import com.equinix.platform.u20241d185.monitoring.domain.model.agregates.AssetRecord;
import com.equinix.platform.u20241d185.monitoring.domain.model.commands.CreateAssetRecordCommand;
import com.equinix.platform.u20241d185.monitoring.interfaces.rest.resources.AssetRecordResource;
import com.equinix.platform.u20241d185.monitoring.interfaces.rest.resources.CreateAssetRecordResource;

import java.time.format.DateTimeFormatter;

public class AssetRecordResourceAssembler {
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public static CreateAssetRecordCommand toCommandFromResource(CreateAssetRecordResource resource){
        return new CreateAssetRecordCommand(
                resource.assetTag(),
                resource.operationMode(),
                resource.targetTemperature(),
                resource.currentTemperature(),
                resource.assetState(),
                resource.generatedAt()
        );
    }
    public static AssetRecordResource toResourceFromEntity(AssetRecord entity){
        return new AssetRecordResource(
                entity.getId(),
                entity.getAssetTag(),
                entity.getOperationMode().name(),
                entity.getTargetTemperature(),
                entity.getCurrentTemperature(),
                entity.getAssetState().name(),
                entity.getGeneratedAt().format(FORMATTER)
        );
    }
}
