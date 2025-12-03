package fr.univ_lyon1.info.m1.cv_search.model;

import fr.univ_lyon1.info.m1.cv_search.model.event.Event;

/**
 * The Observer interface defines the contract for all observers
 * in the Observer design pattern.
 */
public interface Observer {

    /**
     * Called by the Model when its state changes.
     * @param event the Event instance that triggered the update
     */
    void update(Event event);
}
