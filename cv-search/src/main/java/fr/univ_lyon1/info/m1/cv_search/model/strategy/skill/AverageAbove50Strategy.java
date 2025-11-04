package fr.univ_lyon1.info.m1.cv_search.model.strategy.skill;

import fr.univ_lyon1.info.m1.cv_search.model.applicant.Applicant;

import java.util.List;

/**
 * Implements 'Average >= 50' strategy.
 */
public class AverageAbove50Strategy implements SelectionStrategy {

    @Override
    public boolean strategy(final Applicant applicant, final List<String> skills) {
        int sum = 0;

        for (String skill : skills) {
            sum += applicant.getSkill(skill);
        }

        if (skills.isEmpty()) {
            return false;
        }

        return (sum / skills.size()) >= 50;
    }

    @Override
    public String toString() {
        return "Average >= 50";
    }
}
