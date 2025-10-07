package fr.univ_lyon1.info.m1.cv_search.model;

import java.util.ArrayList;
import java.util.List;

/**
 * The {@code Model} class represents the data part of the application in an MVC architecture.
 * <p>
 * It follows the <b>Observer design pattern</b>: observers can be registered to the model
 * and will be notified whenever the model's state changes.
 * </p>
 */
public class Model {

    private List<Observer> observers = new ArrayList<>();

    /**
     * Registers a new {@link Observer} to this model.
     *
     * @param observer the observer to add
     */
    private void addObserver(final Observer observer) {
        observers.add(observer);
    }

    /**
     * Removes an {@link Observer} from this model.
     *
     * @param observer the observer to remove
     */
    private void removeObserver(final Observer observer) {
        observers.remove(observer);
    }

    /**
     * Notifies all registered observers that the state of the model has changed.
     * <p>
     * This will trigger each observer's {@code update} method,
     * passing this model as a parameter.
     * </p>
     */
    public void notifyObservers() {
        for (Observer observer : observers) {
            observer.update(this);
        }
    }
}
