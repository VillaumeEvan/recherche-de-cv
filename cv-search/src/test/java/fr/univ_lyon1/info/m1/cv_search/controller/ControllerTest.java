package fr.univ_lyon1.info.m1.cv_search.controller;

import fr.univ_lyon1.info.m1.cv_search.model.facade.FacadeSearch;
import fr.univ_lyon1.info.m1.cv_search.model.strategy.experience.ExperienceStrategy;
import fr.univ_lyon1.info.m1.cv_search.model.strategy.skill.SelectionStrategy;
import fr.univ_lyon1.info.m1.cv_search.view.View;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Collections;
import java.util.List;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.any;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.anyString;




class ControllerTest {

    private Controller controller;
    private FacadeSearch mockFacade;
    private View mockView;

    @BeforeEach
    void setUp() {
        mockView = mock(View.class);
        List<View> views = Collections.singletonList(mockView);

        mockFacade = mock(FacadeSearch.class);

        controller = new Controller(views, mockFacade);
    }

    @Test
    void testInitSetConfiguresViewAndStrategies() {
        controller.initSet();

        verify(mockFacade).setStrategyFacade(any(SelectionStrategy.class));
        verify(mockFacade).setExperienceFacade(any(ExperienceStrategy.class));

        verify(mockView).setOnAddSkill(any());
        verify(mockView).setOnSearch(any());
        verify(mockView).setOnRemoveSkill(any());
        verify(mockView).setOnChangeStrategie(any());
    }

    @Test
    void testAddSkillWithValidText() {
        String skillToAdd = "Java";
        when(mockView.getNewSkillText()).thenReturn(skillToAdd);

        controller.addSkill(mockView);

        verify(mockFacade).addSkillFacade(skillToAdd);
    }

    @Test
    void testAddSkillWithEmptyText() {
        when(mockView.getNewSkillText()).thenReturn("");
        controller.addSkill(mockView);
        verify(mockFacade, never()).addSkillFacade(anyString());
    }

    @Test
    void testRemoveSkill() {
        String skillToRemove = "Python";
        controller.removeSkill(skillToRemove);
        verify(mockFacade).removeSkillFacade(skillToRemove);
    }

    @Test
    void testSearch() {
        controller.search();
        verify(mockFacade).searchFacade();
    }

    @Test
    void testChangeStrategy() {
        SelectionStrategy mockStrategy = mock(SelectionStrategy.class);
        controller.changeStrategy(mockStrategy);
        verify(mockFacade).setStrategyFacade(mockStrategy);
    }

    @Test
    void testChangeExperience() {
        ExperienceStrategy mockExpStrategy = mock(ExperienceStrategy.class);
        controller.changeExperience(mockExpStrategy);
        verify(mockFacade).setExperienceFacade(mockExpStrategy);
    }

    @Test
    void testChangeTheme() {
        controller.changeTheme();
        verify(mockFacade).changeThemeFacade();
    }
}
