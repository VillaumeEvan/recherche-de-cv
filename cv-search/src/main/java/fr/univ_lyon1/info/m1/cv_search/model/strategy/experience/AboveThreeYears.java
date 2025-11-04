package fr.univ_lyon1.info.m1.cv_search.model.strategy.experience;

import fr.univ_lyon1.info.m1.cv_search.model.applicant.Applicant;

import java.util.List;

/**
 * Implements '3+ years' strategy.
 */
public class AboveThreeYears implements ExperienceStrategy {

    @Override
    public boolean strategy(final Applicant applicant, final List<String> skills) {
        for (final String skill : skills) {
            if (applicant.getYear(skill) < 3) {
                return false;
            }
        }
        return true;
    }

    @Override
    public String toString() {
        return "3+ year";
    }
}
