package com.equinix.platform.u20241d185.elite.interfaces.rest;

import com.equinix.platform.u20241d185.elite.application.internal.queryservices.AssetQueryServiceImpl;
import com.equinix.platform.u20241d185.elite.domain.model.queries.GetAllAssetsQuery;
import com.equinix.platform.u20241d185.elite.interfaces.rest.resources.AssetResource;
import com.equinix.platform.u20241d185.elite.interfaces.rest.transform.AssetResourceFromEntityAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("api/v1/assets")
@Tag(name = "Assets", description = "Asset Management Endpoints")
public class AssetController {
    private final AssetQueryServiceImpl assetQueryService;

    public AssetController(AssetQueryServiceImpl assetQueryService){
        this.assetQueryService = assetQueryService;
    }

    @GetMapping
    @Operation(summary = "Get all registered assets", description = "Retrieves all resgistered asset metric from the")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully retrieved assets listing")
    })
    public ResponseEntity<List<AssetResource>> getAllAssets() {
        var query = new GetAllAssetsQuery();
        var assets = assetQueryService.handle(query);
        var resources = assets.stream().map(AssetResourceFromEntityAssembler::toResourceFromEntity)
                .toList();

        return ResponseEntity.ok(resources);
    }

}
