package com.example.ecommerce.shared.message.adapter;

import com.example.ecommerce.shared.message.port.MessagePublisherPort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class EventPublisher implements MessagePublisherPort {

    private final ApplicationEventPublisher applicationEventPublisher;

    @Override
    public void publish(Object event) {
        log.info("도메인 이벤트 발행: {}", event.getClass().getSimpleName());
        applicationEventPublisher.publishEvent(event);
    }
}
