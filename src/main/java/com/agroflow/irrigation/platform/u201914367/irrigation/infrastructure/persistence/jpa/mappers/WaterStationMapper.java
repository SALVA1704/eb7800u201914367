package com.agroflow.irrigation.platform.u201914367.irrigation.infrastructure.persistence.jpa.mappers;

import com.agroflow.irrigation.platform.u201914367.irrigation.domain.model.aggregates.WaterStation;
import com.agroflow.irrigation.platform.u201914367.irrigation.domain.model.valueobjects.WaterVolume;
import com.agroflow.irrigation.platform.u201914367.irrigation.infrastructure.persistence.jpa.embeddables.WaterVolumeEmbeddable;
import com.agroflow.irrigation.platform.u201914367.irrigation.infrastructure.persistence.jpa.entities.WaterStationJpaEntity;



public class WaterStationMapper {


    public static WaterStationJpaEntity toJpaFromEntity(WaterStation waterStation) {
        var jpaEntity = new WaterStationJpaEntity();
        jpaEntity.setId(waterStation.getId());
        jpaEntity.setStationCode(waterStation.getStationCode());
        jpaEntity.setLocationCode(waterStation.getLocationCode());
        jpaEntity.setAvailableVolume(new WaterVolumeEmbeddable(
                waterStation.getAvailableVolume().amount(), waterStation.getAvailableVolume().unit()));
        jpaEntity.setActiveOrderId(waterStation.getActiveOrderId());
        jpaEntity.setVersion(waterStation.getVersion());
        return jpaEntity;
    }


    public static WaterStation toDomainFromJpa(WaterStationJpaEntity jpaEntity) {
        return WaterStation.rehydrate(
                jpaEntity.getId(),
                jpaEntity.getStationCode(),
                jpaEntity.getLocationCode(),
                new WaterVolume(jpaEntity.getAvailableVolume().getAmount(), jpaEntity.getAvailableVolume().getUnit()),
                jpaEntity.getActiveOrderId(),
                jpaEntity.getVersion()
        );
    }
}
