package com.agroflow.irrigation.platform.u201914367.irrigation.interfaces.rest.transform;

import com.agroflow.irrigation.platform.u201914367.irrigation.interfaces.rest.resources.WaterVolumeResource;
import com.agroflow.irrigation.platform.u201914367.shared.domain.model.valueobjects.WaterVolume;

public class WaterVolumeResourceFromValueObjectAssembler {


    public static WaterVolumeResource toResourceFromValueObject(WaterVolume waterVolume) {
        var amount = waterVolume.amount().stripTrailingZeros();
        if (amount.scale() < 0) {
            amount = amount.setScale(0);
        }
        return new WaterVolumeResource(amount, waterVolume.unit());
    }
}
