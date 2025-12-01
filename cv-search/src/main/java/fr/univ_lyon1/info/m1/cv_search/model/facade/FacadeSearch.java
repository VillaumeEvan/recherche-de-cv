package fr.univ_lyon1.info.m1.cv_search.model.facade;

import fr.univ_lyon1.info.m1.cv_search.model.Model;
import fr.univ_lyon1.info.m1.cv_search.model.strategy.experience.ExperienceStrategy;
import fr.univ_lyon1.info.m1.cv_search.model.strategy.skill.SelectionStrategy;
import fr.univ_lyon1.info.m1.cv_search.view.View;

import java.util.List;

/**
 * Facade class to simplify interactions with the {@link Model}.
 * <p>
 * Provides high-level methods to set strategies, manage skills, perform searches,
 * and register observers without exposing the internal details of the model.
 * </p>
 */
public class FacadeSearch {
    private final Model model;

    /**
     * Constructs a new FacadeSearch using the singleton instance of the Model.
     */
    public FacadeSearch() {
        this.model = Model.getInstance();
    }

    /**
     * Sets the selection strategy in the model.
     *
     * @param currentStrategy the strategy to apply
     */
    public void setStrategyFacade(final SelectionStrategy currentStrategy) {
        model.setStrategy(currentStrategy);
    }

    /**
     * Adds a skill to the model.
     *
     * @param skill the skill to add
     */
    public void addSkillFacade(final String skill) {
        model.addSkill(skill);
    }

    /**
     * Removes a skill from the model.
     *
     * @param button the skill to remove
     */
    public void removeSkillFacade(final String button) {
        model.removeSkill(button);
    }

    /**
     * Executes a search in the model using the current strategy and skills.
     */
    public void searchFacade() {
        model.search();
    }

    /**
     * Registers a list of views as observers of the model.
     *
     * @param views the list of views to add as observers
     */
    public void addObserverFacade(final List<View> views) {
        for (View view : views) {
            model.addObserver(view);
        }
    }

    /**
     * Sets the current experience strategy in the model.
     *
     * @param experience the experience strategy to apply
     */
    public void setExperienceFacade(final ExperienceStrategy experience) {
        model.setExperience(experience);
    }

    /**
     * Delegates the theme change request to the model.
     */
    public void changeThemeFacade() {
        model.changeTheme();
    }
}
