package com.example.fitness.config;

import org.springframework.stereotype.Component;

import java.util.concurrent.atomic.AtomicInteger;

/** Общая последовательность идентификаторов для объектов приложения. */
@Component
public class IdGenerator {
    private final AtomicInteger sequence = new AtomicInteger(1);

    public int nextId() {
        return sequence.getAndIncrement();
    }
}
