package com.agroflow.irrigation.platform.u201914367.irrigation.interfaces.rest.controllers;

import com.agroflow.irrigation.platform.u201914367.irrigation.application.commandservices.SupplyOrderCommandService;
import com.agroflow.irrigation.platform.u201914367.irrigation.interfaces.rest.resources.CreateSupplyOrderResource;
import com.agroflow.irrigation.platform.u201914367.irrigation.interfaces.rest.transform.CreateSupplyOrderCommandFromResourceAssembler;
import com.agroflow.irrigation.platform.u201914367.irrigation.interfaces.rest.transform.SupplyOrderResourceFromEntityAssembler;
import com.agroflow.irrigation.platform.u201914367.shared.interfaces.rest.transform.ResponseEntityAssembler;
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

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;


@RestController
@RequestMapping(value = "/api/v1/supply-orders", produces = APPLICATION_JSON_VALUE)
@Tag(name = "Supply Orders", description = "Supply order registration endpoints")
public class SupplyOrdersController {
    private final SupplyOrderCommandService supplyOrderCommandService;

    public SupplyOrdersController(SupplyOrderCommandService supplyOrderCommandService) {
        this.supplyOrderCommandService = supplyOrderCommandService;
    }

    @PostMapping
    @Operation(summary = "Register a supply order",
            description = "Register supply orders")
    @ApiResponses({
            @ApiResponse(responseCode = "201"),
            @ApiResponse(responseCode = "400"),
            @ApiResponse(responseCode = "404"),
            @ApiResponse(responseCode = "409"),
            @ApiResponse(responseCode = "422")})
    public ResponseEntity<?> createSupplyOrder(@RequestBody CreateSupplyOrderResource resource) {
        var command = CreateSupplyOrderCommandFromResourceAssembler.toCommandFromResource(resource);
        var result = supplyOrderCommandService.handle(command);
        return ResponseEntityAssembler.toResponseEntityFromResult(
                result, SupplyOrderResourceFromEntityAssembler::toResourceFromEntity, HttpStatus.CREATED);
    }
}
