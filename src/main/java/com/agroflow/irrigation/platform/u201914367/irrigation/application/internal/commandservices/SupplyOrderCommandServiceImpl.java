package com.agroflow.irrigation.platform.u201914367.irrigation.application.internal.commandservices;

import com.agroflow.irrigation.platform.u201914367.irrigation.application.commands.CreateSupplyOrderCommand;
import com.agroflow.irrigation.platform.u201914367.irrigation.application.commandservices.SupplyOrderCommandService;
import com.agroflow.irrigation.platform.u201914367.irrigation.domain.model.aggregates.SupplyOrder;
import com.agroflow.irrigation.platform.u201914367.irrigation.domain.model.valueobjects.OrderStatus;
import com.agroflow.irrigation.platform.u201914367.irrigation.domain.repositories.SupplyOrderRepository;
import com.agroflow.irrigation.platform.u201914367.irrigation.domain.repositories.WaterStationRepository;
import com.agroflow.irrigation.platform.u201914367.shared.application.result.ApplicationError;
import com.agroflow.irrigation.platform.u201914367.shared.application.result.Result;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.interceptor.TransactionAspectSupport;


@Service
public class SupplyOrderCommandServiceImpl implements SupplyOrderCommandService {
    private final SupplyOrderRepository supplyOrderRepository;
    private final WaterStationRepository waterStationRepository;

    public SupplyOrderCommandServiceImpl(SupplyOrderRepository supplyOrderRepository,
                                         WaterStationRepository waterStationRepository) {
        this.supplyOrderRepository = supplyOrderRepository;
        this.waterStationRepository = waterStationRepository;
    }

    @Override
    @Transactional
    public Result<SupplyOrder, ApplicationError> handle(CreateSupplyOrderCommand command) {
        var optionalWaterStation = waterStationRepository.findById(command.stationId());
        if (optionalWaterStation.isEmpty()) {
            return Result.failure(ApplicationError.notFound("water station", command.stationId().toString()));
        }
        var waterStation = optionalWaterStation.get();
        if (!waterStation.isEligibleForSupply()) {
            return Result.failure(ApplicationError.conflict("water station", "water station is not available"));
        }
        if (!waterStation.usesSameUnitAs(command.requestedVolume())) {
            return Result.failure(ApplicationError.businessRuleViolation(
                    "volume unit", "volume unit is not valid"));
        }
        if (!waterStation.hasEnoughVolumeFor(command.requestedVolume())) {
            return Result.failure(ApplicationError.businessRuleViolation(
                    "available volume", "volume is not enough"));
        }
        var supplyOrder = SupplyOrder.create(command.stationId(), command.farmCode(),
                command.requestedVolume(), OrderStatus.PENDING, command.requestedAt());
        try {
            var savedSupplyOrder = supplyOrderRepository.save(supplyOrder);
            return Result.success(savedSupplyOrder);
        } catch (OptimisticLockingFailureException | IllegalStateException exception) {
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            return Result.failure(ApplicationError.conflict("water station", "water station conflict"));
        }
    }
}
