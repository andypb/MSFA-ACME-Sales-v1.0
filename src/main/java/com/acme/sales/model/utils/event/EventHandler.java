package com.acme.sales.model.utils.event;

/**
 * Handles the events
 */
public interface EventHandler<E extends Event> {
    void handle(E event);
}


