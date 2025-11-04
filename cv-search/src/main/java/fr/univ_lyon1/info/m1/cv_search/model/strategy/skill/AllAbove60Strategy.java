package fr.univ_lyon1.info.m1.cv_search.model.strategy.skill;

import fr.univ_lyon1.info.m1.cv_search.model.applicant.Applicant;

import java.util.List;

/**
 * Implements 'All >= 60' strategy.
 */
public class AllAbove60Strategy implements SelectionStrategy {

    @Override
    public boolean strategy(final Applicant applicant, final List<String> skills) {
        for (String skill : skills) {
            if (applicant.getSkill(skill) < 60) {
                return false;
            }
        }

        return true;
    }

    @Override
    public String toString() {
        return "All >= 60";
    }
}
