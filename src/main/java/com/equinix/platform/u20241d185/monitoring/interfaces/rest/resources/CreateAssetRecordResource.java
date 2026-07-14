package com.equinix.platform.u20241d185.monitoring.interfaces.rest.resources;

public record CreateAssetRecordResource(
        String assetTag,
        String operationMode,
        Double targetTemperature,
        Double currentTemperature,
        String assetState,
        String generatedAt
        ) {
}
