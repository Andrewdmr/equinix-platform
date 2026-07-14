package com.equinix.platform.u20241d185.elite.application.internal.eventhandlers;

import com.equinix.platform.u20241d185.elite.domain.model.valueobjects.AssetTag;
import com.equinix.platform.u20241d185.elite.domain.repositories.AssetRepository;
import com.equinix.platform.u20241d185.monitoring.domain.model.events.AssetRecordRegisteredEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class AssetRecordRegisteredEventHandler {

    private final AssetRepository assetRepository;

    public AssetRecordRegisteredEventHandler(AssetRepository assetRepository) {
        this.assetRepository = assetRepository;
    }

    @EventListener
    @Transactional
    public void on(AssetRecordRegisteredEvent event) {
        var tag = new AssetTag(event.getAssetTag());
        assetRepository.findByAssetTag(tag).ifPresent(asset -> {
            if (!asset.getPreferredTemperature().equals(event.getTargetTemperature())) {
                asset.updatePreferredTemperature(event.getTargetTemperature());
                assetRepository.save(asset);
            }
        });
    }
}