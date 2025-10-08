package fr.univ_lyon1.info.m1.cv_search.model;

import fr.univ_lyon1.info.m1.cv_search.model.event.Event;

/**
 * The {@code Observer} interface defines the contract for all observers
 * in the Observer design pattern.
 * <p>
 * Classes implementing this interface can subscribe to a {@link Model}
 * in order to be notified whenever its state changes.
 * </p>
 */
public interface Observer {

    /**
     * Called by the {@link Model} when its state changes.
     *
     * @param event the {@link Event} instance that triggered the update
     */
    void update(Event event);
}
