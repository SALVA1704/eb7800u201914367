package com.agroflow.irrigation.platform.u201914367.irrigation.interfaces.rest.transform;


import com.agroflow.irrigation.platform.u201914367.irrigation.domain.model.aggregates.WaterStation;
import com.agroflow.irrigation.platform.u201914367.irrigation.interfaces.rest.resources.WaterStationResource;

public class WaterStationResourceFromEntityAssembler {

    public static WaterStationResource toResourceFromEntity(WaterStation entity) {
        var availableVolume = WaterVolumeResourceFromValueObjectAssembler.toResourceFromValueObject(entity.getAvailableVolume());
        return new WaterStationResource(entity.getId(), entity.getStationCode(), entity.getLocationCode(),
                availableVolume, entity.getActiveOrderId(), entity.getStationStatus().name());
    }
}
