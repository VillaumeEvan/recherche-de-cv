package fr.univ_lyon1.info.m1.cv_search.model;

import fr.univ_lyon1.info.m1.cv_search.model.applicant.Applicant;
import fr.univ_lyon1.info.m1.cv_search.model.applicant.ApplicantList;
import fr.univ_lyon1.info.m1.cv_search.model.applicant.ApplicantListBuilder;
import fr.univ_lyon1.info.m1.cv_search.model.applicant.Works;
import fr.univ_lyon1.info.m1.cv_search.model.event.Event;
import fr.univ_lyon1.info.m1.cv_search.model.event.EventType;
import fr.univ_lyon1.info.m1.cv_search.model.strategy.experience.ExperienceStrategy;
import fr.univ_lyon1.info.m1.cv_search.model.strategy.skill.SelectionStrategy;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Comparator;

/**
 * The {@code Model} class represents the data part of the application in an MVC architecture.
 * <p>
 * It follows the <b>Observer design pattern</b>: observers can be registered to the model
 * and will be notified whenever the model's state changes.
 * </p>
 */
public final class Model {

    private static Model instance;

    /**
     * Returns the single instance of the {@code Model}.
     * <p>
     * If the instance does not yet exist, it is created.
     * </p>
     *
     * @return the unique {@code Model} instance
     */
    public static Model getInstance() {
        if (instance == null) {
            instance = new Model();
        }
        return instance;
    };

    /**
     * Private constructor to enforce the Singleton pattern.
     * <p>
     * Initializes the list of applicants, observers, and skills.
     * </p>
     */
    private Model() {
        applicants = new ApplicantListBuilder(new File(".")).build();
        observers = new ArrayList<>();
        skills = new ArrayList<>();
    }

    private ApplicantList applicants;
    private List<Observer> observers;
    private List<String> skills;
    private SelectionStrategy strategy;
    private ExperienceStrategy experience;

    /**
     * Returns the list of all applicants managed by this model.
     *
     * @return the {@link ApplicantList} of applicants
     */
    public ApplicantList getApplicants() {
        return applicants;
    }

    /**
     * Computes the average value of an applicant's skills if they match the given selection
     * strategy.
     *
     * @param applicant the applicant whose skills are evaluated
     * @param selection the strategy used to determine if the applicant should be considered
     * @param skills    the list of skill names to compute the average from
     * @return a string containing the applicant's name and average score if they match the
     * strategy, or an empty string otherwise
     */
    public String getAverage2(final Applicant applicant, final SelectionStrategy selection,
                             final ExperienceStrategy experience, final List<String> skills) {
        String text = "";
        if (selection.strategy(applicant, skills) && experience.strategy(applicant, skills)) {
            int sum = 0;

            for (String skill : skills) {
                sum += applicant.getSkill(skill);
            }

            double avg = skills.isEmpty() ? 0 : (double) sum / skills.size();
            text = applicant.getName() + " (Avg : " + avg + ")";
        }
        return text;
    }

    /**
     * Computes the average skill score of an applicant based on the given
     * selection and experience strategies, and returns a formatted result.
     *
     * @param applicant the applicant to evaluate
     * @param selection the selection strategy to apply
     * @param experience the experience strategy to apply
     * @param skills the list of skills to consider
     * @return an ApplicantResult containing the formatted text and average score
     */
    public ApplicantResult getAverage(final Applicant applicant, final SelectionStrategy selection,
                             final ExperienceStrategy experience, final List<String> skills) {
        String text = "";
        double avg = 0;
        if (selection.strategy(applicant, skills) && experience.strategy(applicant, skills)) {
            int sum = 0;

            for (String skill : skills) {
                sum += applicant.getSkill(skill);
            }

            avg = skills.isEmpty() ? 0 : (double) sum / skills.size();
            text = "\n" + applicant.getName() + " (Avg : " + avg + ") :";
            for (Works work : applicant.getWorks()) {
                List<String> matchingSkills = new ArrayList<>();
                for (String skill : work.getSkill()) {
                    if (skills.contains(skill)) {
                        matchingSkills.add(skill);
                    }
                }
                if (!matchingSkills.isEmpty()) {
                    int years = work.getYears();
                    text += "\n     - " + work.getCorp() + " : " + years + " years ("
                            + String.join(",", matchingSkills) + ")";
                }
            }
        }

        return new ApplicantResult(text, avg);
    }


    /**
     * Sets the selection strategy used by the model and notifies observers of the change.
     *
     * @param strategy the new {@link SelectionStrategy} to apply
     */
    public void setStrategy(final SelectionStrategy strategy) {
        this.strategy = strategy;
        notifyObservers(new Event(EventType.STRATEGY_CHANGED, strategy));
    }

    /**
     * Updates the current experience strategy and notifies all observers.
     *
     * @param experience the new experience strategy to set
     */
    public void setExperience(final ExperienceStrategy experience) {
        this.experience = experience;
        notifyObservers(new Event(EventType.EXPERIENCE_CHANGED, experience));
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

    /**
     * Adds a new skill to the list if it does not already exist,
     * then notifies all observers about the addition.
     *
     * @param skill the name of the skill to add
     */
    public void addSkill(final String skill) {
        if (!skills.contains(skill)) {
            skills.add(skill);
            notifyObservers(new Event(EventType.SKILL_ADDED, skill));
        }
    }

    /**
     * Removes a skill from the list if it exists,
     * then notifies all observers about the removal.
     *
     * @param skill the name of the skill to remove
     */
    public void removeSkill(final String skill) {
        if (skills.remove(skill)) {
            notifyObservers(new Event(EventType.SKILL_REMOVED, skill));
        }
    }

    /**
     * Performs a search using the current {@link SelectionStrategy} and the selected skills.
     * <p>
     * The result is a text containing the names and average scores of all matching applicants,
     * which is then sent to all observers as an event.
     * </p>
     */
    public void search() {
        StringBuilder texts = new StringBuilder();
        Map<Double, String> map = new HashMap<>();
        for (Applicant applicant : applicants) {
            if (!skills.isEmpty()) {
                ApplicantResult applicantResult =
                        getAverage(applicant, strategy, experience, skills);
                String text = applicantResult.getText();
                map.put(applicantResult.getAverage(), text);
            }
        }
        List<Double> keys = new ArrayList<>(map.keySet());
        keys.sort(Comparator.reverseOrder());
        for (int i = 0; i < keys.size(); i++) {
            String text = map.get(keys.get(i));
            if (!text.isEmpty()) {
                texts.append(text).append("\n");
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
    public void notifyObservers(final Event event) {
        for (Observer observer : observers) {
            observer.update(event);
        }
    }
}
