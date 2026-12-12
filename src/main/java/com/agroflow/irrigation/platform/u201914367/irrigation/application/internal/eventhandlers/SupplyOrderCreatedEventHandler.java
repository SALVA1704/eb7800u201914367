package com.agroflow.irrigation.platform.u201914367.irrigation.application.internal.eventhandlers;

import com.agroflow.irrigation.platform.u201914367.irrigation.application.commands.ReserveWaterVolumeCommand;
import com.agroflow.irrigation.platform.u201914367.irrigation.application.commandservices.WaterStationCommandService;
import com.agroflow.irrigation.platform.u201914367.irrigation.domain.model.events.SupplyOrderCreatedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

@Service
public class SupplyOrderCreatedEventHandler {
    private final WaterStationCommandService waterStationCommandService;

    public SupplyOrderCreatedEventHandler(WaterStationCommandService waterStationCommandService) {
        this.waterStationCommandService = waterStationCommandService;
    }
    @EventListener
    public void on(SupplyOrderCreatedEvent event) {
        var command = new ReserveWaterVolumeCommand(event.stationId(), event.orderId(), event.requestedVolume());
        waterStationCommandService.handle(command);
    }
}
