package fr.univ_lyon1.info.m1.cv_search.model.strategy;

import fr.univ_lyon1.info.m1.cv_search.model.applicant.Applicant;
import fr.univ_lyon1.info.m1.cv_search.model.strategy.skill.AverageAbove50Strategy;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertEquals;

class AverageAbove50StrategyTest {

    @Test
    void strategy() {
        Applicant applicant = new Applicant();
        applicant.setSkill("Java", 70);
        applicant.setSkill("Python", 65);

        AverageAbove50Strategy strategy = new AverageAbove50Strategy();
        List<String> skills = List.of("Java", "Python");

        // Cas où la moyenne des compétences sont >= 50
        assertTrue(strategy.strategy(applicant, skills));

        // Cas où la moyenne des compétence est < 50
        applicant.setSkill("Python", 10);
        assertFalse(strategy.strategy(applicant, skills));
    }

    @Test
    void testToString() {
        AverageAbove50Strategy strategy = new AverageAbove50Strategy();
        assertEquals("Average >= 50", strategy.toString());
    }
}
