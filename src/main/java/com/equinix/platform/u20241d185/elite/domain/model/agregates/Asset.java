package com.equinix.platform.u20241d185.elite.domain.model.agregates;

import com.equinix.platform.u20241d185.elite.domain.model.valueobjects.AssetTag;
import com.equinix.platform.u20241d185.shared.domain.model.entities.AuditableModel;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Asset extends AuditableModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Embedded
    @Column(nullable = false, unique = true)
    private AssetTag assetTag;

    @Column(nullable = false)
    private Long roomId;

    @Column(nullable = false)
    private Double preferredTemperature;

    public Asset(AssetTag assetTag, Long roomId, Double preferredTemperature) {

        if(roomId == null || roomId <= 0)
            throw new IllegalArgumentException("Room ID must be e positive number");

        this.assetTag = assetTag;
        this.roomId = roomId;
        this.preferredTemperature = preferredTemperature;
    }

    public void updatePreferredTemperature(Double preferredTemperature) {
        this.preferredTemperature = preferredTemperature;
    }

}
