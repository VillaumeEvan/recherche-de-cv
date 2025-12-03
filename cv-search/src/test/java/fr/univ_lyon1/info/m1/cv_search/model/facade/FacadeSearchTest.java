package fr.univ_lyon1.info.m1.cv_search.model.facade;

import fr.univ_lyon1.info.m1.cv_search.model.strategy.skill.AllAbove50Strategy;
import fr.univ_lyon1.info.m1.cv_search.model.strategy.skill.SelectionStrategy;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

class FacadeSearchTest {


    @Test
    void setStrategyFacade() {
        FacadeSearch facade = new FacadeSearch();
        SelectionStrategy strategy = new AllAbove50Strategy();
        assertDoesNotThrow(() -> facade.setStrategyFacade(strategy));
    }

    @Test
    void addSkillFacade() {
        FacadeSearch facade = new FacadeSearch();
        assertDoesNotThrow(() -> facade.addSkillFacade("Java"));
    }

    @Test
    void removeSkillFacade() {
        FacadeSearch facade = new FacadeSearch();
        facade.addSkillFacade("Python");
        assertDoesNotThrow(() -> facade.removeSkillFacade("Python"));
    }

    @Test
    void searchFacade() {
        FacadeSearch facade = new FacadeSearch();
        assertDoesNotThrow(facade::searchFacade);
    }
}
