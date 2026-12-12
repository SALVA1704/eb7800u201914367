package com.agroflow.irrigation.platform.u201914367.irrigation.domain.model.aggregates;

import com.agroflow.irrigation.platform.u201914367.irrigation.domain.model.valueobjects.OrderStatus;
import com.agroflow.irrigation.platform.u201914367.irrigation.domain.model.valueobjects.WaterVolume;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class SupplyOrder {
    private Long id;
    private Long stationId;
    private String farmCode;
    private WaterVolume requestedVolume;
    private OrderStatus orderStatus;
    private LocalDateTime requestedAt;

    public SupplyOrder(Long id, Long stationId, String farmCode, WaterVolume requestedVolume, OrderStatus orderStatus, LocalDateTime requestedAt) {
        this.id = id;
        this.stationId = stationId;
        this.farmCode = farmCode;
        this.requestedVolume = requestedVolume;
        this.orderStatus = orderStatus;
        this.requestedAt = requestedAt;
    }
    public static SupplyOrder create( Long stationId, String farmCode, WaterVolume requestedVolume, OrderStatus orderStatus, LocalDateTime requestedAt) {
        var supplyOrder = new SupplyOrder(null,stationId,farmCode,requestedVolume,orderStatus,requestedAt);
        return supplyOrder;
    }

    public static SupplyOrder rehydrate(Long id, Long stationId, String farmCode, WaterVolume requestedVolume, OrderStatus orderStatus, LocalDateTime requestedAt) {
        var supplyOrder = new SupplyOrder(id,stationId,farmCode,requestedVolume,orderStatus,requestedAt);
        return supplyOrder;
    }
}
