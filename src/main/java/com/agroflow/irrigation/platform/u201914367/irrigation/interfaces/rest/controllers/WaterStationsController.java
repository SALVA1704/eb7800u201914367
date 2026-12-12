package com.agroflow.irrigation.platform.u201914367.irrigation.interfaces.rest.controllers;

import com.agroflow.irrigation.platform.u201914367.irrigation.application.queries.GetAllWaterStationsQuery;
import com.agroflow.irrigation.platform.u201914367.irrigation.application.queryservices.WaterStationQueryService;
import com.agroflow.irrigation.platform.u201914367.irrigation.interfaces.rest.resources.WaterStationResource;
import com.agroflow.irrigation.platform.u201914367.irrigation.interfaces.rest.transform.WaterStationResourceFromEntityAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;


@RestController
@RequestMapping(value = "/api/v1/water-stations", produces = APPLICATION_JSON_VALUE)
@Tag(name = "Water Stations", description = "Water station query endpoints")
public class WaterStationsController {
    private final WaterStationQueryService waterStationQueryService;

    public WaterStationsController(WaterStationQueryService waterStationQueryService) {
        this.waterStationQueryService = waterStationQueryService;
    }

    @GetMapping
    @Operation(summary = "Get all water stations",
            description = "Returns every water station with its activeOrderId (also when it is null) and its calculated stationStatus.")
    @ApiResponses(@ApiResponse(responseCode = "200", description = "List of water stations"))
    public ResponseEntity<List<WaterStationResource>> getAllWaterStations() {
        var waterStations = waterStationQueryService.handle(new GetAllWaterStationsQuery());
        var resources = waterStations.stream().map(WaterStationResourceFromEntityAssembler::toResourceFromEntity).toList();
        return ResponseEntity.ok(resources);
    }
}
