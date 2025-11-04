package fr.univ_lyon1.info.m1.cv_search.model.strategy.skill;

import fr.univ_lyon1.info.m1.cv_search.model.applicant.Applicant;

import java.util.List;

/**
 * Implements 'one >= 70' strategy.
 */
public class OneAbove70Strategy implements SelectionStrategy {

    @Override
    public boolean strategy(final Applicant applicant, final List<String> skills) {
        for (String skill : skills) {
            if (applicant.getSkill(skill) >= 70) {
                return true;
            }
        }
        return false;
    }

    @Override
    public String toString() {
        return "One >= 70";
    }
}
