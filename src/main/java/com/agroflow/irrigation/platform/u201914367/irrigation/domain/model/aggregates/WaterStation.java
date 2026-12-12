package com.agroflow.irrigation.platform.u201914367.irrigation.domain.model.aggregates;

import com.agroflow.irrigation.platform.u201914367.irrigation.domain.model.valueobjects.StationStatus;
import com.agroflow.irrigation.platform.u201914367.irrigation.domain.model.valueobjects.WaterVolume;
import lombok.Getter;

@Getter
public class WaterStation {
    private Long id;
    private String stationCode;
    private String locationCode;
    private WaterVolume availableVolume;
    private Long activeOrderId;
    private Long version;

    private WaterStation(Long id, String stationCode, String locationCode, WaterVolume availableVolume, Long activeOrderId, Long version) {
        this.id = id;
        this.stationCode = stationCode;
        this.locationCode = locationCode;
        this.availableVolume = availableVolume;
        this.activeOrderId = activeOrderId;
        this.version = version;
    }

    public static WaterStation create(String stationCode, String locationCode, WaterVolume availableVolume) {
        if (stationCode == null || !stationCode.matches("AF-[0-9]{6}")) {
            throw new IllegalArgumentException("water-station.station-code.invalid");
        }
        if (locationCode == null || locationCode.isBlank()) {
            throw new IllegalArgumentException("water-station.location-code.required");
        }
        if (availableVolume == null) {
            throw new IllegalArgumentException("water-station.available-volume.required");
        }
        return new WaterStation(null, stationCode, locationCode, availableVolume, null, null);
    }

    public static WaterStation rehydrate(Long id, String stationCode, String locationCode, WaterVolume availableVolume, Long activeOrderId, Long version) {
        return new WaterStation(id, stationCode, locationCode, availableVolume, activeOrderId, version);
    }

    public StationStatus getStationStatus() {
        if (availableVolume.isPositive() && activeOrderId == null) {
            return StationStatus.AVAILABLE;
        }
        return StationStatus.UNAVAILABLE;
    }

    public boolean isEligibleForSupply() {
        return getStationStatus() == StationStatus.AVAILABLE;
    }


    public boolean usesSameUnitAs(WaterVolume requestedVolume) {
        return availableVolume.hasSameUnitAs(requestedVolume);
    }

    public boolean hasEnoughVolumeFor(WaterVolume requestedVolume) {
        return !requestedVolume.isGreaterThan(availableVolume);
    }

    public boolean isReservedFor(Long orderId) {
        return orderId.equals(activeOrderId);
    }


    public void reserve(Long orderId, WaterVolume requestedVolume) {
        if (!isEligibleForSupply()) {
            throw new IllegalStateException("water-station.not-available");
        }
        if (!usesSameUnitAs(requestedVolume)) {
            throw new IllegalStateException("supply-order.requested-volume.unit-mismatch");
        }
        if (!hasEnoughVolumeFor(requestedVolume)) {
            throw new IllegalStateException("supply-order.requested-volume.insufficient");
        }
        availableVolume = availableVolume.subtract(requestedVolume);
        activeOrderId = orderId;
    }
}
