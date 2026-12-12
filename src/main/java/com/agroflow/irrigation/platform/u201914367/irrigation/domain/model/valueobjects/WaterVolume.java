package com.agroflow.irrigation.platform.u201914367.irrigation.domain.model.valueobjects;

import java.math.BigDecimal;
import java.util.Objects;

public record WaterVolume(BigDecimal amount, String unit) {

    public WaterVolume {
        if (amount == null) {
            throw new IllegalArgumentException("water volume cannot be null");
        }
        if (amount.signum() < 0) {
            throw new IllegalArgumentException("water volume is invalid");
        }
        if (amount.stripTrailingZeros().scale() > 2) {
            throw new IllegalArgumentException("water volume is invalid");
        }
        if (amount.precision() - amount.scale() > 13) {
            throw new IllegalArgumentException("water volume is invalid");
        }
        if (!"M3".equals(unit) && !"L".equals(unit)) {
            throw new IllegalArgumentException("water volume is invalid");
        }
    }

    public boolean isPositive() {
        return amount.signum() > 0;
    }

    public boolean hasSameUnitAs(WaterVolume other) {
        return unit.equals(other.unit());
    }

    public boolean isGreaterThan(WaterVolume other) {
        return amount.compareTo(other.amount()) > 0;
    }

    public WaterVolume subtract(WaterVolume other) {
        if (!hasSameUnitAs(other)) {
            throw new IllegalArgumentException("water volume unit is not the same");
        }
        var result = amount.subtract(other.amount());
        if (result.signum() < 0) {
            throw new IllegalArgumentException("water volume cannot be negative");
        }
        return new WaterVolume(result, unit);
    }

}
