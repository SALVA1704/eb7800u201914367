package com.agroflow.irrigation.platform.u201914367.irrigation.interfaces.rest.resources;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;


public record WaterVolumeResource(
        @Schema(description = "Amount with up to two decimal places", example = "18.5") BigDecimal amount,
        @Schema(description = "Unit: M3 (cubic meters) or L (liters)", example = "M3") String unit) {
}
