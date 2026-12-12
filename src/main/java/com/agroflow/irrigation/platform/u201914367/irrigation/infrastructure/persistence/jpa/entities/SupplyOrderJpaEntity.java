package com.agroflow.irrigation.platform.u201914367.irrigation.infrastructure.persistence.jpa.entities;

import com.agroflow.irrigation.platform.u201914367.irrigation.domain.model.valueobjects.OrderStatus;
import com.agroflow.irrigation.platform.u201914367.irrigation.domain.model.valueobjects.WaterVolume;

import java.time.LocalDateTime;

public class SupplyOrderJpaEntity {
    private Long id;
    private Long stationId;
    private String farmCode;
    private WaterVolume requestedVolume;
    private OrderStatus orderStatus;
    private LocalDateTime requestedAt;
}
