package com.ecommerce.main.order.dto;

import com.ecommerce.main.order.entity.OrderStatus;

import java.math.BigInteger;

public record AllOrderStatus(OrderStatus status, Long Count) {
}
