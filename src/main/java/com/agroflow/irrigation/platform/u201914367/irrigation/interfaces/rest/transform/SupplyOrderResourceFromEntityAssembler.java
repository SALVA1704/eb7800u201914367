package com.agroflow.irrigation.platform.u201914367.irrigation.interfaces.rest.transform;


import com.agroflow.irrigation.platform.u201914367.irrigation.domain.model.aggregates.SupplyOrder;
import com.agroflow.irrigation.platform.u201914367.irrigation.interfaces.rest.resources.SupplyOrderResource;


public class SupplyOrderResourceFromEntityAssembler {

    public static SupplyOrderResource toResourceFromEntity(SupplyOrder entity) {
        var requestedVolume = WaterVolumeResourceFromValueObjectAssembler.toResourceFromValueObject(entity.getRequestedVolume());
        return new SupplyOrderResource(entity.getId(), entity.getStationId(), entity.getFarmCode(),
                requestedVolume, entity.getRequestedAt(), entity.getOrderStatus().name());
    }
}
