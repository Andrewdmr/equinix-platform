package com.equinix.platform.u20241d185.elite.application.internal.eventhandlers;

import com.equinix.platform.u20241d185.elite.domain.model.agregates.Asset;
import com.equinix.platform.u20241d185.elite.domain.model.valueobjects.AssetTag;
import com.equinix.platform.u20241d185.elite.domain.repositories.AssetRepository;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ApplicationReadyEventHandler {

    private final AssetRepository assetRepository;

    public ApplicationReadyEventHandler(AssetRepository assetRepository){
        this.assetRepository = assetRepository;
    }


    @EventListener(ApplicationReadyEvent.class)
    public void onApplicationReady(){
        if(assetRepository.count() == 0){
            List<Asset> initialAssets = List.of(
                    new Asset(new AssetTag("SRV-EQX-SV-0001"), 12L, 22.0),
                    new Asset(new AssetTag("CRAC-EQX-AC-0103"), 5L, 20.0),
                    new Asset(new AssetTag("UPS-EQX-UP-0201"), 9L, 23.5),
                    new Asset(new AssetTag("PDU-EQX-PD-0310"), 5L, 21.0)
            );
            assetRepository.saveAll(initialAssets);
        }
    }
}
