package com.example.ecommerce.shared.message.port;

public interface MessagePublisherPort {
    void publish(Object event);
}
