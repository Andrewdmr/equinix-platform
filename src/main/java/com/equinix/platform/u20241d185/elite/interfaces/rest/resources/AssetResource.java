package com.equinix.platform.u20241d185.elite.interfaces.rest.resources;

public record AssetResource(
        Long id,
        String assetTag,
        Long roomId,
        Double preferredTemperature){
}
