package fr.univ_lyon1.info.m1.cv_search.model.strategy;

import fr.univ_lyon1.info.m1.cv_search.model.applicant.Applicant;
import fr.univ_lyon1.info.m1.cv_search.model.strategy.skill.OneAbove70Strategy;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertEquals;

class OneAbove70StrategyTest {

    @Test
    void strategy() {
        Applicant applicant = new Applicant();
        applicant.setSkill("Java", 70);
        applicant.setSkill("Python", 65);

        OneAbove70Strategy strategy = new OneAbove70Strategy();
        List<String> skills = List.of("Java", "Python");

        // Cas une des compétences est >= 70
        assertTrue(strategy.strategy(applicant, skills));

        // Cas où toutes les compétences sont < 70
        applicant.setSkill("Java", 50);
        assertFalse(strategy.strategy(applicant, skills));
    }

    @Test
    void testToString() {
        OneAbove70Strategy strategy = new OneAbove70Strategy();
        assertEquals("One >= 70", strategy.toString());
    }
}
