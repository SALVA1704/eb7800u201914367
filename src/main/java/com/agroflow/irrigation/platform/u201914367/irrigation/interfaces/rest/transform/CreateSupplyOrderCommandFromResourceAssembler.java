package com.agroflow.irrigation.platform.u201914367.irrigation.interfaces.rest.transform;


import com.agroflow.irrigation.platform.u201914367.irrigation.application.commands.CreateSupplyOrderCommand;
import com.agroflow.irrigation.platform.u201914367.irrigation.domain.model.valueobjects.WaterVolume;
import com.agroflow.irrigation.platform.u201914367.irrigation.interfaces.rest.resources.CreateSupplyOrderResource;



public class CreateSupplyOrderCommandFromResourceAssembler {

    public static CreateSupplyOrderCommand toCommandFromResource(CreateSupplyOrderResource resource) {
        WaterVolume requestedVolume = null;
        if (resource.requestedVolume() != null) {
            requestedVolume = new WaterVolume(resource.requestedVolume().amount(), resource.requestedVolume().unit());
        }
        return new CreateSupplyOrderCommand(resource.stationId(), resource.farmCode(), requestedVolume, resource.requestedAt());
    }
}
