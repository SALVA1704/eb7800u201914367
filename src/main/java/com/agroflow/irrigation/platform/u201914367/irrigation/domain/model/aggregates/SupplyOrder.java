package com.agroflow.irrigation.platform.u201914367.irrigation.domain.model.aggregates;

import com.agroflow.irrigation.platform.u201914367.irrigation.domain.model.events.SupplyOrderCreatedEvent;
import com.agroflow.irrigation.platform.u201914367.irrigation.domain.model.valueobjects.OrderStatus;
import com.agroflow.irrigation.platform.u201914367.irrigation.domain.model.valueobjects.WaterVolume;
import com.agroflow.irrigation.platform.u201914367.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class SupplyOrder extends AbstractDomainAggregateRoot<SupplyOrder> {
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
        return new SupplyOrder(null,stationId,farmCode,requestedVolume,orderStatus,requestedAt);
    }

    public static SupplyOrder rehydrate(Long id, Long stationId, String farmCode, WaterVolume requestedVolume, OrderStatus orderStatus, LocalDateTime requestedAt) {
        return new SupplyOrder(id,stationId,farmCode,requestedVolume,orderStatus,requestedAt);
    }
    public void onCreated() {
        registerDomainEvent(new SupplyOrderCreatedEvent(stationId, id, requestedVolume, requestedAt));
    }
}
