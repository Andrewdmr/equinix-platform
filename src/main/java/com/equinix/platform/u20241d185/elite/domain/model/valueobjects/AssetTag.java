package com.equinix.platform.u20241d185.elite.domain.model.valueobjects;

import jakarta.persistence.Embeddable;

@Embeddable
public record AssetTag(String value) {
    public AssetTag {
        if (value == null || value.isEmpty()) {
            throw new IllegalArgumentException("Asset tag cannot be null or empty");
        }
        if(!value.matches("^[A-Z]+-[A-Z]+-[A-Z]+-\\d+$")) {
            throw new IllegalArgumentException("Asset tag does not follow the valid equinx format (PREFIX-TYPE-CODE).");
        }
    }
}
