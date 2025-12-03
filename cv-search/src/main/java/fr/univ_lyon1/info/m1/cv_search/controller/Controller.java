package fr.univ_lyon1.info.m1.cv_search.controller;

import fr.univ_lyon1.info.m1.cv_search.model.facade.FacadeSearch;
import fr.univ_lyon1.info.m1.cv_search.model.strategy.experience.ExperienceStrategy;
import fr.univ_lyon1.info.m1.cv_search.model.strategy.experience.ExperienceStrategyFactory;
import fr.univ_lyon1.info.m1.cv_search.model.strategy.skill.SelectionStrategyFactory;
import fr.univ_lyon1.info.m1.cv_search.model.strategy.skill.SelectionStrategy;
import fr.univ_lyon1.info.m1.cv_search.view.View;

import java.util.List;

/**
 * The Controller is the link between the Model and the View.
 */
public class Controller {

    private final FacadeSearch facade;
    private final List<View> views;

    /**
     * Creates a new Controller with the model and view.
     * @param views  the view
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
     * Initializes the controller by setting up available selection strategies and set up observer.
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
     * Call the Facade to add a new skill from the input field
     * to the view unless the input is empty.
     * @param view the view
     */
    public void addSkill(final View view) {
        String skill = view.getNewSkillText();

        if (skill.isEmpty()) {
            return;
        }

        facade.addSkillFacade(skill);
    }

    /**
     * Call the Facade to remove a skill from the selected skills.
     * @param button the skill to remove
     */
    public void removeSkill(final String button) {
        facade.removeSkillFacade(button);
    }

    /**
     * Call the Facade to changes the current selection strategy of the model.
     * @param strategy the new selection strategy to apply
     */
    public void changeStrategy(final SelectionStrategy strategy) {
        facade.setStrategyFacade(strategy);
    }

    /**
     * Changes the current experience strategy used by the model via the facade.
     * @param experience the new filter for years of experience to apply
     */
    public void changeExperience(final ExperienceStrategy experience) {
        facade.setExperienceFacade(experience);
    }

    /**
     * Call the Facade to executes the applicant search using the currently selected strategy.
     */
    public void search() {
        facade.searchFacade();
    }

    /**
     * Call the Facade to switch from light mode to dark mode and vice versa.
     */
    public void changeTheme() {
        facade.changeThemeFacade();
    }
}
