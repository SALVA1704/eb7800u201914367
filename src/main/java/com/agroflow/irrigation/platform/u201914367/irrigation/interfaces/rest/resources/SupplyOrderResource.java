package com.agroflow.irrigation.platform.u201914367.irrigation.interfaces.rest.resources;

import com.agroflow.irrigation.platform.u201914367.irrigation.interfaces.rest.resources.WaterVolumeResource;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;


public record SupplyOrderResource(
        Long id,
        Long stationId,
        String farmCode,
        WaterVolumeResource requestedVolume,
        @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
        @Schema(type = "string")
        LocalDateTime requestedAt,
        String orderStatus) {
}
