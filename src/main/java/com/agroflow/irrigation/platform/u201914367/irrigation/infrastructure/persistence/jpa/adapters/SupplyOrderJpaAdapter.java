package com.agroflow.irrigation.platform.u201914367.irrigation.infrastructure.persistence.jpa.adapters;

import com.agroflow.irrigation.platform.u201914367.irrigation.domain.model.aggregates.SupplyOrder;
import com.agroflow.irrigation.platform.u201914367.irrigation.domain.repositories.SupplyOrderRepository;
import com.agroflow.irrigation.platform.u201914367.irrigation.infrastructure.persistence.jpa.mappers.SupplyOrderMapper;
import com.agroflow.irrigation.platform.u201914367.irrigation.infrastructure.persistence.jpa.repositories.SupplyOrderJpaRepository;
import com.agroflow.irrigation.platform.u201914367.shared.infrastructure.events.DomainEventPublisher;
import org.springframework.stereotype.Repository;

@Repository
public class SupplyOrderJpaAdapter implements SupplyOrderRepository {
    private final SupplyOrderJpaRepository supplyOrderJpaRepository;
    private final DomainEventPublisher domainEventPublisher;

    public SupplyOrderJpaAdapter(SupplyOrderJpaRepository supplyOrderJpaRepository,
                                 DomainEventPublisher domainEventPublisher) {
        this.supplyOrderJpaRepository = supplyOrderJpaRepository;
        this.domainEventPublisher = domainEventPublisher;
    }

    @Override
    public SupplyOrder save(SupplyOrder supplyOrder) {
        boolean isNew = supplyOrder.getId() == null;
        var saved = supplyOrderJpaRepository.saveAndFlush(SupplyOrderMapper.toJpaFromEntity(supplyOrder));
        var savedSupplyOrder = SupplyOrderMapper.toDomainFromJpa(saved);
        if (isNew) {
            savedSupplyOrder.onCreated();
            domainEventPublisher.publishAndClearEvents(savedSupplyOrder);
        }
        return savedSupplyOrder;
    }
}
