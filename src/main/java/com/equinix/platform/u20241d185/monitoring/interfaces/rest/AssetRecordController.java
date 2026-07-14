package com.equinix.platform.u20241d185.monitoring.interfaces.rest;

import com.equinix.platform.u20241d185.monitoring.application.internal.commandservices.AssetRecordCommandServiceImpl;
import com.equinix.platform.u20241d185.monitoring.interfaces.rest.resources.AssetRecordResource;
import com.equinix.platform.u20241d185.monitoring.interfaces.rest.resources.CreateAssetRecordResource;
import com.equinix.platform.u20241d185.monitoring.interfaces.rest.transform.AssetRecordResourceAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/asset-records")
@Tag(name = "Asset Records", description = "Operational Telemetry Logging Endpoints")
public class AssetRecordController {

    private final AssetRecordCommandServiceImpl assetRecordCommandService;

    public AssetRecordController(AssetRecordCommandServiceImpl assetRecordCommandService) {
        this.assetRecordCommandService = assetRecordCommandService;
    }

    @PostMapping
    @Operation(summary = "Register a new telemetry snapshot", description = "Stores physical operating states and streams integration updates across contexts.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Telemetry record compiled and written successfully"),
            @ApiResponse(responseCode = "400", description = "Validation parameters violated or unmapped references parsed")
    })
    public ResponseEntity<AssetRecordResource> createAssetRecord(@RequestBody CreateAssetRecordResource resource) {
        var command = AssetRecordResourceAssembler.toCommandFromResource(resource);
        var record = assetRecordCommandService.handle(command);
        var outboundResource = AssetRecordResourceAssembler.toResourceFromEntity(record);
        return new ResponseEntity<>(outboundResource, HttpStatus.CREATED);
    }
}