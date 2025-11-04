package fr.univ_lyon1.info.m1.cv_search.model.strategy;

import fr.univ_lyon1.info.m1.cv_search.model.applicant.Applicant;
import fr.univ_lyon1.info.m1.cv_search.model.strategy.skill.AllAbove60Strategy;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertEquals;

class AllAbove60StrategyTest {

    @Test
    void strategy() {
        Applicant applicant = new Applicant();
        applicant.setSkill("Java", 70);
        applicant.setSkill("Python", 65);

        AllAbove60Strategy strategy = new AllAbove60Strategy();
        List<String> skills = List.of("Java", "Python");

        // Cas où toutes les compétences sont >= 60
        assertTrue(strategy.strategy(applicant, skills));

        // Cas où une compétence est < 60
        applicant.setSkill("Python", 55);
        assertFalse(strategy.strategy(applicant, skills));
    }

    @Test
    void testToString() {
        AllAbove60Strategy strategy = new AllAbove60Strategy();
        assertEquals("All >= 60", strategy.toString());
    }
}
