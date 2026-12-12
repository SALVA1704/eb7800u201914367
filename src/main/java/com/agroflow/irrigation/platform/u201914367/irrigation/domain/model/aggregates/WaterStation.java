package com.agroflow.irrigation.platform.u201914367.irrigation.domain.model.aggregates;

import com.agroflow.irrigation.platform.u201914367.irrigation.domain.model.valueobjects.WaterVolume;
import lombok.Getter;

@Getter
public class WaterStation {
    private Long id;
    private String stationCode;
    private String locationCode;
    private WaterVolume availableVolume;
    private Long activeOrderId;

    public WaterStation(Long id, String stationCode, String locationCode, WaterVolume availableVolume, Long activeOrderId) {
        this.id = id;
        this.stationCode = stationCode;
        this.locationCode = locationCode;
        this.availableVolume = availableVolume;
        this.activeOrderId = activeOrderId;
    }

    public static WaterStation create ( String stationCode, String locationCode, WaterVolume availableVolume, Long activeOrderId) {
        var waterStation = new WaterStation(null,stationCode,locationCode,availableVolume,activeOrderId);
        return waterStation;
    }
    public static WaterStation rehydrate ( Long id, String stationCode, String locationCode, WaterVolume availableVolume, Long activeOrderId) {
        var waterStation = new WaterStation(id,stationCode,locationCode,availableVolume,activeOrderId);
        return waterStation;
    }
}
