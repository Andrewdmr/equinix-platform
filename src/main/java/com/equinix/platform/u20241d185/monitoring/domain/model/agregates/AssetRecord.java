package com.equinix.platform.u20241d185.monitoring.domain.model.agregates;

import com.equinix.platform.u20241d185.monitoring.domain.model.enumerations.AssetState;
import com.equinix.platform.u20241d185.monitoring.domain.model.enumerations.OperationMode;
import com.equinix.platform.u20241d185.shared.domain.model.entities.AuditableModel;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class AssetRecord extends AuditableModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String assetTag;

    @Enumerated(EnumType.ORDINAL)
    @Column(nullable = false)
    private OperationMode operationMode;

    @Column(nullable = false)
    private Double targetTemperature;

    @Column(nullable = false)
    private Double currentTemperature;

    @Enumerated(EnumType.ORDINAL)
    @Column(nullable = false)
    private AssetState assetState;

    @Column(nullable = false)
    private LocalDateTime generatedAt;


    public AssetRecord(String assetTag, OperationMode operationMode, Double targetTemperature,Double currentTemperature, AssetState assetState, LocalDateTime generatedAt) {

        if(targetTemperature == null || targetTemperature < 18.0 || targetTemperature > 27.0)
            throw new IllegalArgumentException("must taget temperature value betwen in 18 and 27");

        if(currentTemperature == null || currentTemperature <= 0)
            throw new IllegalArgumentException("Must validate positive");

        if(generatedAt == null || generatedAt.isAfter(LocalDateTime.now())) {
            throw new IllegalArgumentException("Generation date cannot be in the future");
        }

        this.assetTag = assetTag;
        this.operationMode = operationMode;
        this.targetTemperature = targetTemperature;
        this.currentTemperature = currentTemperature;
        this.assetState = assetState;
        this.generatedAt = generatedAt;
    }

}
