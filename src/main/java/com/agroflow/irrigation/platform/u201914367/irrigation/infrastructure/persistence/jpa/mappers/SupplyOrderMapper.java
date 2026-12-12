package com.agroflow.irrigation.platform.u201914367.irrigation.infrastructure.persistence.jpa.mappers;

import com.agroflow.irrigation.platform.u201914367.irrigation.domain.model.aggregates.SupplyOrder;
import com.agroflow.irrigation.platform.u201914367.irrigation.domain.model.valueobjects.WaterVolume;
import com.agroflow.irrigation.platform.u201914367.irrigation.infrastructure.persistence.jpa.embeddables.WaterVolumeEmbeddable;
import com.agroflow.irrigation.platform.u201914367.irrigation.infrastructure.persistence.jpa.entities.SupplyOrderJpaEntity;

public class SupplyOrderMapper {

    public static SupplyOrderJpaEntity toJpaFromEntity(SupplyOrder supplyOrder) {
        var jpaEntity = new SupplyOrderJpaEntity();
        jpaEntity.setId(supplyOrder.getId());
        jpaEntity.setStationId(supplyOrder.getStationId());
        jpaEntity.setFarmCode(supplyOrder.getFarmCode());
        jpaEntity.setRequestedVolume(new WaterVolumeEmbeddable(
                supplyOrder.getRequestedVolume().amount(), supplyOrder.getRequestedVolume().unit()));
        jpaEntity.setOrderStatus(supplyOrder.getOrderStatus());
        jpaEntity.setRequestedAt(supplyOrder.getRequestedAt());
        return jpaEntity;
    }

    public static SupplyOrder toDomainFromJpa(SupplyOrderJpaEntity jpaEntity) {
        return SupplyOrder.rehydrate(
                jpaEntity.getId(),
                jpaEntity.getStationId(),
                jpaEntity.getFarmCode(),
                new WaterVolume(jpaEntity.getRequestedVolume().getAmount(), jpaEntity.getRequestedVolume().getUnit()),
                jpaEntity.getOrderStatus(),
                jpaEntity.getRequestedAt()
        );
    }
}
