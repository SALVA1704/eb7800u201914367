package com.agroflow.irrigation.platform.u201914367.irrigation.infrastructure.persistence.jpa.embeddables;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;


@Embeddable
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class WaterVolumeEmbeddable {
    private BigDecimal amount;
    private String unit;
}
