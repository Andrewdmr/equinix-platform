package com.equinix.platform.u20241d185.monitoring.domain.model.commands;

public record CreateAssetRecordCommand(
        String assetTag,
        String operationMode,
        Double targetTemperature,
        Double currentTemperature,
        String assetState,
        String generatedAt) {
}
