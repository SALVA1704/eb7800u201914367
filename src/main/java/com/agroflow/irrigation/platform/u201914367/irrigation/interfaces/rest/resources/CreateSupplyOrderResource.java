package com.agroflow.irrigation.platform.u201914367.irrigation.interfaces.rest.resources;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;


public record CreateSupplyOrderResource(
        @Schema(description = "Id", example = "1") Long stationId,
        @Schema(description = "Farm code") String farmCode,
        WaterVolumeResource requestedVolume,
        @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
        @Schema(type = "string", description = "Request date and time ")
        LocalDateTime requestedAt) {
}
