package com.agroflow.irrigation.platform.u201914367.irrigation.application.commands;


import com.agroflow.irrigation.platform.u201914367.irrigation.domain.model.valueobjects.WaterVolume;

public record ReserveWaterVolumeCommand(Long stationId, Long orderId, WaterVolume requestedVolume) {
}
