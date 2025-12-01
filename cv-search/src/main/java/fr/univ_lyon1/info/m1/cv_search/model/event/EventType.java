package fr.univ_lyon1.info.m1.cv_search.model.event;

/**
 * Represents the different types of events that can occur in the application.
 * <p>
 * These event types are used to notify observers of changes in the model.
 * </p>
 */
public enum EventType {
    SKILL_ADDED,
    SKILL_REMOVED,
    STRATEGY_CHANGED,
    SEARCH,
    EXPERIENCE_CHANGED,
    CHANGE_THEME
}
