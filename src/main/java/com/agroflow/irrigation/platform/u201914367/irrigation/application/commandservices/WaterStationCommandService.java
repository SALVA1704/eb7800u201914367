package com.agroflow.irrigation.platform.u201914367.irrigation.application.commandservices;


import com.agroflow.irrigation.platform.u201914367.irrigation.application.commands.ReserveWaterVolumeCommand;
import com.agroflow.irrigation.platform.u201914367.irrigation.application.commands.SeedWaterStationsCommand;

public interface WaterStationCommandService {

    void handle(SeedWaterStationsCommand command);

    void handle(ReserveWaterVolumeCommand command);
}
