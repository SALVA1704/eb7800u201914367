package com.agroflow.irrigation.platform.u201914367.irrigation.infrastructure.persistence.jpa.adapters;

import com.agroflow.irrigation.platform.u201914367.irrigation.domain.model.aggregates.WaterStation;
import com.agroflow.irrigation.platform.u201914367.irrigation.domain.repositories.WaterStationRepository;
import com.agroflow.irrigation.platform.u201914367.irrigation.infrastructure.persistence.jpa.mappers.WaterStationMapper;
import com.agroflow.irrigation.platform.u201914367.irrigation.infrastructure.persistence.jpa.repositories.WaterStationJpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


@Repository
public class WaterStationJpaAdapter implements WaterStationRepository {
    private final WaterStationJpaRepository waterStationJpaRepository;

    public WaterStationJpaAdapter(WaterStationJpaRepository waterStationJpaRepository) {
        this.waterStationJpaRepository = waterStationJpaRepository;
    }

    @Override
    public Optional<WaterStation> findById(Long id) {
        return waterStationJpaRepository.findById(id).map(WaterStationMapper::toDomainFromJpa);
    }

    @Override
    public List<WaterStation> findAll() {
        return waterStationJpaRepository.findAll().stream().map(WaterStationMapper::toDomainFromJpa).toList();
    }

    @Override
    public WaterStation save(WaterStation waterStation) {
        var saved = waterStationJpaRepository.saveAndFlush(WaterStationMapper.toJpaFromEntity(waterStation));
        return WaterStationMapper.toDomainFromJpa(saved);
    }

    @Override
    public long count() {
        return waterStationJpaRepository.count();
    }
}
