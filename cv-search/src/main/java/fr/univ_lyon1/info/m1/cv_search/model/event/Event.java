package fr.univ_lyon1.info.m1.cv_search.model.event;

/**
 * Represents an event in the application, used to notify observers.
 * <p>
 * Each event has a type and optional data associated with it.
 * </p>
 *
 * @see EventType
 */
public class Event {
    private final EventType type;
    private final Object data;

    /**
     * Constructs a new Event with the given type and data.
     *
     * @param type the type of the event
     * @param data optional data associated with the event
     */
    public Event(final EventType type, final Object data) {
        this.type = type;
        this.data = data;
    }

    /**
     * Returns the type of this event.
     *
     * @return the event type
     */
    public EventType getType() {
        return type;
    }

    /**
     * Returns the data associated with this event.
     *
     * @return the event data, may be null
     */
    public Object getData() {
        return data;
    }
}
