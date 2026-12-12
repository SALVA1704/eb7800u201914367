package com.agroflow.irrigation.platform.u201914367.irrigation.application.commands;


import com.agroflow.irrigation.platform.u201914367.irrigation.domain.model.valueobjects.WaterVolume;

import java.time.LocalDateTime;
import java.time.ZoneId;

public record CreateSupplyOrderCommand(Long stationId, String farmCode, WaterVolume requestedVolume, LocalDateTime requestedAt) {

    public CreateSupplyOrderCommand {
        if (stationId == null || stationId <= 0) {
            throw new IllegalArgumentException("supply order station id is not valid");
        }
        if (farmCode == null || !farmCode.matches("[A-Z]{3}[0-9]{3}")) {
            throw new IllegalArgumentException("supply order farm code is not valid");
        }
        if (requestedVolume == null) {
            throw new IllegalArgumentException("supply order requested volume is required");
        }
        if (!requestedVolume.isPositive()) {
            throw new IllegalArgumentException("supply order requested volume is not positive");
        }
        if (requestedAt == null) {
            throw new IllegalArgumentException("supply order requested at is required");
        }
        if (requestedAt.isAfter(LocalDateTime.now(ZoneId.of("America/Lima")))) {
            throw new IllegalArgumentException("supply order requested at is not valid ");
        }
    }
}
