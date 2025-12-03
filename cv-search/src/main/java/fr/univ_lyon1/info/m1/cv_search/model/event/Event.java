package fr.univ_lyon1.info.m1.cv_search.model.event;

/**
 * Represents an event in the application notified to the observers.
 */
public class Event {
    private final EventType type;
    private final Object data;

    /**
     * Constructs an Event with the provided data.
     * @param type the type of the event
     * @param data the data associated to the event
     */
    public Event(final EventType type, final Object data) {
        this.type = type;
        this.data = data;
    }

    /**
     * Returns the type of the event.
     * @return the event type
     */
    public EventType getType() {
        return type;
    }

    /**
     * Returns the data associated to the event.
     * @return the event data
     */
    public Object getData() {
        return data;
    }
}
