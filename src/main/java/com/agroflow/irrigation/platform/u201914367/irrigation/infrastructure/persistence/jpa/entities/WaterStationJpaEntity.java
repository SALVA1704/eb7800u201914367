package com.agroflow.irrigation.platform.u201914367.irrigation.infrastructure.persistence.jpa.entities;

import com.agroflow.irrigation.platform.u201914367.irrigation.domain.model.valueobjects.WaterVolume;
import com.agroflow.irrigation.platform.u201914367.irrigation.infrastructure.persistence.jpa.embeddables.WaterVolumeEmbeddable;
import com.agroflow.irrigation.platform.u201914367.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Entity
@Table(name = "water_stations")
@Getter
@Setter
@NoArgsConstructor
public class WaterStationJpaEntity extends AuditableAbstractPersistenceEntity {
    @Column(nullable = false, unique = true, length = 9)
    private String stationCode;

    @Column(nullable = false)
    private String locationCode;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "amount", column = @Column(name = "available_volume_amount", nullable = false, precision = 15, scale = 2)),
            @AttributeOverride(name = "unit", column = @Column(name = "available_volume_unit", nullable = false, length = 2))})
    private WaterVolumeEmbeddable availableVolume;

    private Long activeOrderId;

    @Version
    private Long version;
}
