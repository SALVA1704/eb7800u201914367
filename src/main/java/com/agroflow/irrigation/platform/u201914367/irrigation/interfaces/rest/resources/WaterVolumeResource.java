package com.agroflow.irrigation.platform.u201914367.irrigation.interfaces.rest.resources;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;


public record WaterVolumeResource(
        @Schema(description = "Amount with two decimals") BigDecimal amount,
        @Schema(description = "Unit: M3 or L ") String unit) {
}
