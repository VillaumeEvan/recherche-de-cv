package fr.univ_lyon1.info.m1.cv_search.controller;

import fr.univ_lyon1.info.m1.cv_search.model.facade.FacadeSearch;
import fr.univ_lyon1.info.m1.cv_search.model.strategy.SelectionStrategyFactory;
import fr.univ_lyon1.info.m1.cv_search.model.strategy.SelectionStrategy;
import fr.univ_lyon1.info.m1.cv_search.view.View;

import java.util.List;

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
            view.setStrategies(strategies, currentStrategy);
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
    public void addSkill(final View view) {
        String skill = view.getNewSkillText();

        if (skill.isEmpty()) {
            return;
        }

        facade.addSkillFacade(skill);
    }

    /**
     * Removes a skill from the model via the facade layer.
     * <p>
     * This method delegates the removal operation to the facade,
     * which handles the underlying model update and event notifications.
     * </p>
     *
     * @param button the name of the skill to remove
     */
    public void removeSkill(final String button) {
        facade.removeSkillFacade(button);
    }

    /**
     * Changes the current selection strategy of the model via the facade layer.
     * <p>
     * The new {@link SelectionStrategy} determines how applicants are filtered or selected.
     * This call is forwarded to the facade, which updates the model and notifies observers.
     * </p>
     *
     * @param strategy the new selection strategy to apply
     */
    public void changeStrategy(final SelectionStrategy strategy) {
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
