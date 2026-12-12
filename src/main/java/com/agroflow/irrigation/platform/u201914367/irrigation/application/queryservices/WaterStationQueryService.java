package com.agroflow.irrigation.platform.u201914367.irrigation.application.queryservices;

import com.agroflow.irrigation.platform.u201914367.irrigation.application.queries.GetAllWaterStationsQuery;
import com.agroflow.irrigation.platform.u201914367.irrigation.domain.model.aggregates.WaterStation;


import java.util.List;


public interface WaterStationQueryService {

    List<WaterStation> handle(GetAllWaterStationsQuery query);
}
