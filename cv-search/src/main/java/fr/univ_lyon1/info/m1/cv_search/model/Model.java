package fr.univ_lyon1.info.m1.cv_search.model;

import java.util.ArrayList;
import java.util.List;

public class Model {
    private List<Observer> observers = new ArrayList<Observer>();

    private void addObserver(Observer observer) {
        observers.add(observer);
    }

    private void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    public void notifyObservers() {
        for (Observer observer : observers) {
            observer.update(this);
        }
    }
}
