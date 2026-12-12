package com.agroflow.irrigation.platform.u201914367.shared.domain.model.valueobjects;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * Immutable value object for a volume of water, shared by the bounded contexts.
 * The amount is required, cannot be negative and must be exactly representable in DECIMAL(15,2):
 * at most two decimal places (extra trailing zeros such as 10.500 are allowed) and at most 13 integer digits.
 * Invalid amounts are rejected, never rounded. The unit is required: M3 (cubic meters) or L (liters).
 * Zero is a valid volume; the supply order is the one that requires a positive volume.
 * Two volumes are equal when they have the same numeric amount and unit, whatever the decimal scale
 * (75 equals 75.00), so equals and hashCode use compareTo and stripTrailingZeros instead of BigDecimal.equals.
 *
 * @param amount the amount of water
 * @param unit the unit of the amount: M3 or L
 * @author Chamorro (U201914367)
 */
public record WaterVolume(BigDecimal amount, String unit) {

    /**
     * Validates the amount and the unit. The exception messages are i18n keys of messages.properties.
     *
     * @throws IllegalArgumentException if the amount or the unit are not valid
     */
    public WaterVolume {
        if (amount == null) {
            throw new IllegalArgumentException("water-volume.amount.required");
        }
        if (amount.signum() < 0) {
            throw new IllegalArgumentException("water-volume.amount.negative");
        }
        if (amount.stripTrailingZeros().scale() > 2) {
            throw new IllegalArgumentException("water-volume.amount.invalid-scale");
        }
        if (amount.precision() - amount.scale() > 13) {
            throw new IllegalArgumentException("water-volume.amount.out-of-range");
        }
        if (!"M3".equals(unit) && !"L".equals(unit)) {
            throw new IllegalArgumentException("water-volume.unit.invalid");
        }
    }

    /**
     * Tells if the amount is greater than 0.00.
     *
     * @return true if the amount is greater than zero
     */
    public boolean isPositive() {
        return amount.signum() > 0;
    }

    /**
     * Tells if the other volume uses exactly the same unit. No conversions are made.
     *
     * @param other the other volume
     * @return true if both units are equal
     */
    public boolean hasSameUnitAs(WaterVolume other) {
        return unit.equals(other.unit());
    }

    /**
     * Tells if this amount is greater than the other amount. Check the unit first with hasSameUnitAs.
     *
     * @param other the other volume
     * @return true if this amount is greater
     */
    public boolean isGreaterThan(WaterVolume other) {
        return amount.compareTo(other.amount()) > 0;
    }

    /**
     * Subtracts a volume and returns a new instance; this one does not change.
     *
     * @param other the volume to subtract
     * @return the new volume with the difference
     * @throws IllegalArgumentException if the units are different or the result is negative
     */
    public WaterVolume subtract(WaterVolume other) {
        if (!hasSameUnitAs(other)) {
            throw new IllegalArgumentException("water-volume.unit.mismatch");
        }
        var result = amount.subtract(other.amount());
        if (result.signum() < 0) {
            throw new IllegalArgumentException("water-volume.subtract.negative");
        }
        return new WaterVolume(result, unit);
    }

    /**
     * Two volumes are equal if they have the same numeric amount and unit, whatever the decimal scale.
     *
     * @param other the other object
     * @return true if both volumes are equivalent
     */
    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WaterVolume that)) {
            return false;
        }
        return amount.compareTo(that.amount()) == 0 && unit.equals(that.unit());
    }

    /**
     * Consistent with equals: 75 and 75.00 give the same hash code.
     *
     * @return the hash code
     */
    @Override
    public int hashCode() {
        return Objects.hash(amount.stripTrailingZeros(), unit);
    }
}
