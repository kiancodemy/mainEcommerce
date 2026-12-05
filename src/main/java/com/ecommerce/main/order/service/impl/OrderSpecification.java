package com.ecommerce.main.order.service.impl;

import com.ecommerce.main.order.entity.Order;
import org.springframework.data.jpa.domain.Specification;

public final class OrderSpecification {

    public static Specification<Order> titleContains(String text) {
        return (root, query, cb) ->
                (text == null || text.isBlank())
                        ? cb.conjunction()
                        : cb.like(
                        cb.lower(root.get("orderNumber")),
                        "%" + text.toLowerCase().trim() + "%"
                );
    }
    public static Specification<Order> status(String status) {

        return (root, query, cb) ->(status==null||status.isBlank())?cb.conjunction():cb.equal(root.get("status"), status);
    }
}
