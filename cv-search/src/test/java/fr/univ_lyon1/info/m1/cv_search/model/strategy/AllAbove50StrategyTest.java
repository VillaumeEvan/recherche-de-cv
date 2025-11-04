package fr.univ_lyon1.info.m1.cv_search.model.strategy;

import fr.univ_lyon1.info.m1.cv_search.model.applicant.Applicant;
import fr.univ_lyon1.info.m1.cv_search.model.strategy.skill.AllAbove50Strategy;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertEquals;

class AllAbove50StrategyTest {

    @Test
    void strategy() {
        Applicant applicant = new Applicant();
        applicant.setSkill("Java", 70);
        applicant.setSkill("Python", 55);

        AllAbove50Strategy strategy = new AllAbove50Strategy();
        List<String> skills = List.of("Java", "Python");

        // Cas où toutes les compétences sont >= 50
        assertTrue(strategy.strategy(applicant, skills));

        // Cas où une compétence est < 50
        applicant.setSkill("Python", 45);
        assertFalse(strategy.strategy(applicant, skills));
    }

    @Test
    void testToString() {
        AllAbove50Strategy strategy = new AllAbove50Strategy();
        assertEquals("All >= 50", strategy.toString());
    }
}
