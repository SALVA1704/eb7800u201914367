package com.agroflow.irrigation.platform.u201914367.irrigation.application.commandservices;

import com.agroflow.irrigation.platform.u201914367.irrigation.application.commands.CreateSupplyOrderCommand;
import com.agroflow.irrigation.platform.u201914367.irrigation.domain.model.aggregates.SupplyOrder;
import com.agroflow.irrigation.platform.u201914367.shared.application.result.Result;
import com.base.platform.u201914367.shared.application.result.ApplicationError;


public interface SupplyOrderCommandService {


    Result<SupplyOrder, ApplicationError> handle(CreateSupplyOrderCommand command);
}
