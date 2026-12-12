package com.agroflow.irrigation.platform.u201914367.irrigation.domain.model.events;



import com.agroflow.irrigation.platform.u201914367.irrigation.domain.model.valueobjects.WaterVolume;

import java.time.LocalDateTime;

/**
 * Domain event published when a supply order is registered, once its id exists and before the transaction commits.
 *
 * @param stationId the id of the water station
 * @param orderId the id of the new supply order
 * @param requestedVolume the requested volume
 * @param requestedAt the request date and time
 * @author Chamorro (U201914367)
 */
public record SupplyOrderCreatedEvent(Long stationId, Long orderId, WaterVolume requestedVolume, LocalDateTime requestedAt) {
}
