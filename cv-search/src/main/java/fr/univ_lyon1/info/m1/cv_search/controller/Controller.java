package fr.univ_lyon1.info.m1.cv_search.controller;

import fr.univ_lyon1.info.m1.cv_search.model.applicant.Applicant;
import fr.univ_lyon1.info.m1.cv_search.model.applicant.ApplicantList;
import fr.univ_lyon1.info.m1.cv_search.model.event.Event;
import fr.univ_lyon1.info.m1.cv_search.model.facade.FacadeSearch;
import fr.univ_lyon1.info.m1.cv_search.model.strategy.*;
import fr.univ_lyon1.info.m1.cv_search.model.Model;
import fr.univ_lyon1.info.m1.cv_search.view.View;

import javafx.scene.control.Button;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static fr.univ_lyon1.info.m1.cv_search.model.event.EventType.*;

/**
 * The {@code Controller} class acts as the link between the {@link Model} and the {@link View}.
 * It manages user interactions from the view, applies strategies to the model,
 * and updates the view accordingly.
 */
public class Controller {

    private final FacadeSearch facade;
    private final List<View> views;

    /**
     * Creates a new Controller with the given model and view.
     *
     * @param views  the view managing the UI
     */
    public Controller(final List<View> views) {
        this.facade = new FacadeSearch();
        this.views = views;
        facade.addObserverFacade(views);

    }

    /**
     * Initializes the controller by setting up available selection strategies
     * and binding UI event handlers for skill addition and applicant search.
     */
    public void initSet() {
        List<SelectionStrategy> strategies = SelectionStrategyFactory.createAll();
        SelectionStrategy currentStrategy = strategies.getFirst();
        facade.setStrategyFacade(currentStrategy);
        for (View view : views) {
            view.setStrategies(strategies, currentStrategy );
            view.setOnAddSkill(event -> addSkill(view));
            view.setOnSearch(event -> search());
            view.setOnRemoveSkill(this::removeSkill);
            view.setOnChangeStrategie(this::changeStrategy);
        }
    }

    /**
     * Adds a new skill from the input field to the view.
     * If the input is empty, nothing is added.
     * The skill is also linked to a button allowing its removal.
     */
    public void addSkill(View view) {
        String skill = view.getNewSkillText();

        if (skill.isEmpty()) {
            return;
        }

        facade.addSkillFacade(skill);
    }

    public void removeSkill(String button) {
        facade.removeSkillFacade(button);
    }

    public void changeStrategy(SelectionStrategy strategy) {
        facade.setStrategyFacade(strategy);
    }

    /**
     * Executes the applicant search using the currently selected strategy and
     * the list of required skills.
     * Results are displayed in the view along with the average skill score
     * of each matching applicant.
     */
    public void search() {
        facade.searchFacade();
    }
}
