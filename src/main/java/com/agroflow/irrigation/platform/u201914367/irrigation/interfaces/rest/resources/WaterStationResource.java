package com.agroflow.irrigation.platform.u201914367.irrigation.interfaces.rest.resources;

import com.agroflow.irrigation.platform.u201914367.irrigation.interfaces.rest.resources.WaterStationResource;
public record WaterStationResource(
        Long id,
        String stationCode,
        String locationCode,
        WaterVolumeResource availableVolume,
        Long activeOrderId,
        String stationStatus) {
}
