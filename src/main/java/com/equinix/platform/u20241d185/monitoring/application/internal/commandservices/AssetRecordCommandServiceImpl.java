package com.equinix.platform.u20241d185.monitoring.application.internal.commandservices;

import com.equinix.platform.u20241d185.monitoring.domain.model.agregates.AssetRecord;
import com.equinix.platform.u20241d185.monitoring.domain.model.commands.CreateAssetRecordCommand;
import com.equinix.platform.u20241d185.monitoring.domain.model.enumerations.AssetState;
import com.equinix.platform.u20241d185.monitoring.domain.model.enumerations.OperationMode;
import com.equinix.platform.u20241d185.monitoring.domain.model.events.AssetRecordRegisteredEvent;
import com.equinix.platform.u20241d185.monitoring.domain.repositories.AssetRecordRepository;
import com.equinix.platform.u20241d185.monitoring.infrastructure.services.ExternalAssetContextFacade;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Service
public class AssetRecordCommandServiceImpl {

    private final AssetRecordRepository assetRecordRepository;
    private final ExternalAssetContextFacade externalAssetContextFacade;
    private final ApplicationEventPublisher eventPublisher;
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public AssetRecordCommandServiceImpl(AssetRecordRepository assetRecordRepository,
                                         ExternalAssetContextFacade externalAssetContextFacade,
                                         ApplicationEventPublisher eventPublisher){
        this.assetRecordRepository = assetRecordRepository;
        this.externalAssetContextFacade = externalAssetContextFacade;
        this.eventPublisher = eventPublisher;
    }

    @Transactional
    public AssetRecord handle(CreateAssetRecordCommand command){
        if(!externalAssetContextFacade.existByAssetTag(command.assetTag())) {
            throw new IllegalArgumentException("The provided assetTag does not match any existing Asset");
        }
        var mode = OperationMode.valueOf(command.operationMode().toUpperCase());
        var state = AssetState.valueOf(command.assetState().toUpperCase());
        var dateTime = LocalDateTime.parse(command.generatedAt(), FORMATTER);

        var record = new AssetRecord(
                command.assetTag(),
                mode,
                command.targetTemperature(),
                command.currentTemperature(),
                state,
                dateTime
        );
        var savedRecord = assetRecordRepository.save(record);

        eventPublisher.publishEvent(new AssetRecordRegisteredEvent(this, savedRecord.getAssetTag(), savedRecord.getTargetTemperature()));
        return  savedRecord;
    }

}
