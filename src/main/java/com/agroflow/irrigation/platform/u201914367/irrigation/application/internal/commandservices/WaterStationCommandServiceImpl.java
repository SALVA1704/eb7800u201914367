package com.agroflow.irrigation.platform.u201914367.irrigation.application.internal.commandservices;

import com.agroflow.irrigation.platform.u201914367.irrigation.application.commands.ReserveWaterVolumeCommand;
import com.agroflow.irrigation.platform.u201914367.irrigation.application.commands.SeedWaterStationsCommand;
import com.agroflow.irrigation.platform.u201914367.irrigation.application.commandservices.WaterStationCommandService;

import com.agroflow.irrigation.platform.u201914367.irrigation.domain.model.aggregates.WaterStation;
import com.agroflow.irrigation.platform.u201914367.irrigation.domain.model.valueobjects.WaterVolume;
import com.agroflow.irrigation.platform.u201914367.irrigation.domain.repositories.WaterStationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
public class WaterStationCommandServiceImpl implements WaterStationCommandService {
    private final WaterStationRepository waterStationRepository;

    public WaterStationCommandServiceImpl(WaterStationRepository waterStationRepository) {
        this.waterStationRepository = waterStationRepository;
    }

    @Override
    @Transactional
    public void handle(SeedWaterStationsCommand command) {
        if (waterStationRepository.count() > 0) {
            return;
        }
        seed("AF-310001", "ICA01", "75", "M3");
        seed("AF-310002", "ICA02", "95000", "L");
        seed("AF-310003", "ICA03", "0", "M3");
        seed("AF-310004", "ICA04", "42.75", "M3");
    }

    private void seed(String stationCode, String locationCode, String amount, String unit) {
        var availableVolume = new WaterVolume(new BigDecimal(amount), unit);
        waterStationRepository.save(WaterStation.create(stationCode, locationCode, availableVolume));
    }

    @Override
    @Transactional(propagation = Propagation.MANDATORY)
    public void handle(ReserveWaterVolumeCommand command) {
        var waterStation = waterStationRepository.findById(command.stationId())
                .orElseThrow(() -> new IllegalStateException("water station is not found"));
        if (waterStation.isReservedFor(command.orderId())) {
            return;
        }
        waterStation.reserve(command.orderId(), command.requestedVolume());
        waterStationRepository.save(waterStation);
    }
}
