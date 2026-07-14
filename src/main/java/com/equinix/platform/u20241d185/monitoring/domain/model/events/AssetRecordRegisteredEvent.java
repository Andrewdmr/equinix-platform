package com.equinix.platform.u20241d185.monitoring.domain.model.events;

import org.springframework.context.ApplicationEvent;

public class AssetRecordRegisteredEvent extends ApplicationEvent {
    private final String assetTag;
    private final Double targetTemperature;

    public AssetRecordRegisteredEvent(Object source, String assetTag, Double targetTemperature){
        super(source);
        this.assetTag = assetTag;
        this.targetTemperature = targetTemperature;
    }
    public String getAssetTag() { return assetTag; }
    public Double getTargetTemperature() { return targetTemperature; }
}
