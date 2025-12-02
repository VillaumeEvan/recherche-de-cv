package fr.univ_lyon1.info.m1.cv_search.controller;

import fr.univ_lyon1.info.m1.cv_search.model.facade.FacadeSearch;
import fr.univ_lyon1.info.m1.cv_search.model.strategy.experience.ExperienceStrategy;
import fr.univ_lyon1.info.m1.cv_search.model.strategy.experience.ExperienceStrategyFactory;
import fr.univ_lyon1.info.m1.cv_search.model.strategy.skill.SelectionStrategyFactory;
import fr.univ_lyon1.info.m1.cv_search.model.strategy.skill.SelectionStrategy;
import fr.univ_lyon1.info.m1.cv_search.view.View;

import java.util.List;

/**
 * The {@code Controller} class acts as the link between the Model and the {@link View}.
 * It manages user interactions from the view, applies strategies to the model,
 * and updates the view accordingly.
 */
public class Controller {

    private final FacadeSearch facade;
    private final List<View> views;

    /**
     * Creates a new Controller with the given view.
     *
     * @param views  the view managing the UI
     */
    public Controller(final List<View> views) {
        this.facade = new FacadeSearch();
        this.views = views;
        facade.addObserverFacade(views);
    }

    /**
     * Creates a new Controller for test with the given the view and facade.
     *
     * @param views  the view managing the UI
     * @param facade  facade
     */
    // controlleur de test
    public Controller(final List<View> views, final FacadeSearch facade) {
        this.views = views;
        this.facade = facade;
        this.facade.addObserverFacade(views);
    }

    /**
     * Initializes the controller by setting up available selection strategies
     * and binding UI event handlers for skill addition and applicant search.
     */
    public void initSet() {
        List<SelectionStrategy> strategies = SelectionStrategyFactory.createAll();
        List<ExperienceStrategy> experiences = ExperienceStrategyFactory.createAll();
        SelectionStrategy currentStrategy = strategies.getFirst();
        ExperienceStrategy currentExperience = experiences.getFirst();

        facade.setStrategyFacade(currentStrategy);
        facade.setExperienceFacade(currentExperience);
        for (View view : views) {
            view.setStrategies(strategies, currentStrategy);
            view.setExperienceBox(experiences, currentExperience);
            view.setOnAddSkill(event -> addSkill(view));
            view.setOnSearch(event -> search());
            view.setOnRemoveSkill(this::removeSkill);
            view.setOnChangeStrategie(this::changeStrategy);
            view.setOnChangeExperience(this::changeExperience);
            view.setDarkMode(event -> changeTheme());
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
     * Changes the current experience strategy used by the model via the facade.
     * <p>
     * This method updates the strategy that determines how applicants are filtered
     * based on their years of experience for the selected skills. The change is
     * delegated to the {@link FacadeSearch}, which will handle the update and
     * notify any observers of the change.
     * </p>
     *
     * @param experience the new {@link ExperienceStrategy} to apply
     */
    public void changeExperience(final ExperienceStrategy experience) {
        facade.setExperienceFacade(experience);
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

    /**
     * Requests a theme change through the facade.
     */
    public void changeTheme() {
        facade.changeThemeFacade();
    }
}
