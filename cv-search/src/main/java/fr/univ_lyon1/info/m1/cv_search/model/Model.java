package fr.univ_lyon1.info.m1.cv_search.model;

import fr.univ_lyon1.info.m1.cv_search.model.applicant.Applicant;
import fr.univ_lyon1.info.m1.cv_search.model.applicant.ApplicantList;
import fr.univ_lyon1.info.m1.cv_search.model.applicant.ApplicantListBuilder;
import fr.univ_lyon1.info.m1.cv_search.model.event.Event;
import fr.univ_lyon1.info.m1.cv_search.model.event.EventType;
import fr.univ_lyon1.info.m1.cv_search.model.strategy.SelectionStrategy;

import java.io.File;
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

    private static Model instance;

    public static Model getInstance() {
        if (instance == null) {
            instance = new Model();
        }
        return instance;
    };

    private Model() {
        applicants = new ApplicantListBuilder(new File(".")).build();
        observers = new ArrayList<>();
        skills = new ArrayList<>();
    }

    private ApplicantList applicants;
    private List<Observer> observers;
    private List<String> skills;
    private SelectionStrategy strategy ;

    public ApplicantList getApplicants() {
        return applicants;
    }

    public String getAverage(Applicant applicant, SelectionStrategy selection, List<String> skills) {
        String text = "";
        if (selection.strategy(applicant, skills)) {
            int sum = 0;

            for (String skill : skills) {
                sum += applicant.getSkill(skill);
            }

            double avg = skills.isEmpty() ? 0 : (double) sum / skills.size();
            text = applicant.getName() + " (Avg : " + avg + ")";
        }
        return text;
    }

    public void setStrategy(SelectionStrategy strategy) {
        this.strategy = strategy;
        notifyObservers(new Event(EventType.STRATEGY_CHANGED, strategy));
    }

    /**
     * Registers a new {@link Observer} to this model.
     *
     * @param observer the observer to add
     */
    public void addObserver(final Observer observer) {
        observers.add(observer);
    }

    /**
     * Removes an {@link Observer} from this model.
     *
     * @param observer the observer to remove
     */
    public void removeObserver(final Observer observer) {
        observers.remove(observer);
    }

    public void addSkill(String skill) {
        if (!skills.contains(skill)) {
            skills.add(skill);
            notifyObservers(new Event(EventType.SKILL_ADDED, skill));
        }
    }

    public void removeSkill(String skill) {
        if (skills.remove(skill)) {
            notifyObservers(new Event(EventType.SKILL_REMOVED, skill));
        }
    }

    public void search(){
        StringBuilder texts = new StringBuilder();
        for (Applicant applicant : applicants) {
            if (!skills.isEmpty()) {
                String text = getAverage(applicant, strategy, skills);
                if (!text.isEmpty()) {
                    texts.append(text).append("\n");
                }
            }
        }
        notifyObservers(new Event(EventType.SEARCH, texts.toString()));
    }

    /**
     * Notifies all registered observers that the state of the model has changed.
     * <p>
     * This will trigger each observer's {@code update} method,
     * passing this model as a parameter.
     * </p>
     */
    public void notifyObservers(Event event) {
        for (Observer observer : observers) {
            observer.update(event);
        }
    }
}
