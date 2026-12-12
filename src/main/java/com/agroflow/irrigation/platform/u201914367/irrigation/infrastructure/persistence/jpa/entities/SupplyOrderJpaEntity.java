package com.agroflow.irrigation.platform.u201914367.irrigation.infrastructure.persistence.jpa.entities;

import com.agroflow.irrigation.platform.u201914367.irrigation.domain.model.valueobjects.OrderStatus;
import com.agroflow.irrigation.platform.u201914367.irrigation.domain.model.valueobjects.WaterVolume;
import com.agroflow.irrigation.platform.u201914367.irrigation.infrastructure.persistence.jpa.embeddables.WaterVolumeEmbeddable;
import com.agroflow.irrigation.platform.u201914367.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

/**
 * JPA persistence entity for the supply order aggregate (table supply_orders).
 * The id, createdAt and updatedAt columns come from AuditableAbstractPersistenceEntity.
 *
 * @author Chamorro (U201914367)
 */
@Entity
@Table(name = "supply_orders")
@Getter
@Setter
@NoArgsConstructor
public class SupplyOrderJpaEntity extends AuditableAbstractPersistenceEntity {
    @Column(nullable = false)
    private Long stationId;

    @Column(nullable = false, length = 6)
    private String farmCode;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "amount", column = @Column(name = "requested_volume_amount", nullable = false, precision = 15, scale = 2)),
            @AttributeOverride(name = "unit", column = @Column(name = "requested_volume_unit", nullable = false, length = 2))})
    private WaterVolumeEmbeddable requestedVolume;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private OrderStatus orderStatus;

    @Column(nullable = false)
    private LocalDateTime requestedAt;
}
