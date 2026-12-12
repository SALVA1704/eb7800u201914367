package com.agroflow.irrigation.platform.u201914367.irrigation.domain.model.valueobjects;

import org.hibernate.query.Order;

public enum OrderStatus {

    PENDING,
    COMPLETED,
    CANCELLED,
    REJECTED;

    public static OrderStatus fromString(String value){
        return OrderStatus.valueOf(value.toUpperCase());
    }

}
