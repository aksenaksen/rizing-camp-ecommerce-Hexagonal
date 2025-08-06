package com.example.ecommerce.shared;

import jakarta.persistence.Entity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class AggregateRoot {

    private final List<Object> domainEvents = new ArrayList<>();

    protected void addDomainEvent(Object domainEvent) {
        domainEvents.add(domainEvent);
    }

    public List<Object> getDomainEvents() {
        return Collections.unmodifiableList(domainEvents);
    }

    public void clearDomainEvents() {
        domainEvents.clear();
    }
}
