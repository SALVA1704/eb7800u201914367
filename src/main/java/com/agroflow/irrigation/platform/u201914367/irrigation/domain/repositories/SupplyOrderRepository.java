package com.agroflow.irrigation.platform.u201914367.irrigation.domain.repositories;

import com.agroflow.irrigation.platform.u201914367.irrigation.domain.model.aggregates.SupplyOrder;

public interface  SupplyOrderRepository {
    SupplyOrder save(SupplyOrder supplyOrder);
}
