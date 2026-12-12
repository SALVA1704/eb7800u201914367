package com.agroflow.irrigation.platform.u201914367.irrigation.interfaces.rest.resources;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;


public record CreateSupplyOrderResource(
        @Schema(description = "Id of the water station", example = "1") Long stationId,
        @Schema(description = "Farm code: 3 uppercase letters and 3 digits", example = "AGR456") String farmCode,
        WaterVolumeResource requestedVolume,
        @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
        @Schema(type = "string", description = "Request date and time (America/Lima)", example = "2026-12-01 07:00:00")
        LocalDateTime requestedAt) {
}
