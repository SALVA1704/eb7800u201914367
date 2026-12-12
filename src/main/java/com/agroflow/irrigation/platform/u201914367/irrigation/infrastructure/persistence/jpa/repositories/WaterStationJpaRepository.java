package com.agroflow.irrigation.platform.u201914367.irrigation.infrastructure.persistence.jpa.repositories;

import com.agroflow.irrigation.platform.u201914367.irrigation.infrastructure.persistence.jpa.entities.WaterStationJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface WaterStationJpaRepository extends JpaRepository<WaterStationJpaEntity, Long> {
}
