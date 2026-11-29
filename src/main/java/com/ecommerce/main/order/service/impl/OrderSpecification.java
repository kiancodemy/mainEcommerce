package com.ecommerce.main.order.service.impl;

import com.ecommerce.main.order.entity.Order;
import org.springframework.data.jpa.domain.Specification;

public final class OrderSpecification {

    public static Specification<Order> titleContains(String text) {

        String escaped =text!=null? text.trim().toLowerCase()
                .replace("\\", "\\\\").replace("%", "\\%").replace("_", "\\_"):null;
        return (root, query, cb) ->(text == null || text.isBlank())?cb.conjunction():
                cb.like(cb.lower(root.get("title")), "%" + escaped + "%", '\\');
    }

    public static Specification<Order> status(String status) {

        return (root, query, cb) ->(status==null)?cb.conjunction():cb.equal(root.get("status"), status);
    }
}
