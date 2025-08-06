package com.example.ecommerce.order.domain.event;

import java.time.LocalDateTime;
import java.util.List;

public record OrderCompletedEvent(
    Long orderId,
    Long customerId,
    List<StockDeductionItem> items,
    LocalDateTime occurredOn
) {}