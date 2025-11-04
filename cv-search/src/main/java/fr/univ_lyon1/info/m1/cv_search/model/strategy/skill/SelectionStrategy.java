package fr.univ_lyon1.info.m1.cv_search.model.strategy.skill;

import fr.univ_lyon1.info.m1.cv_search.model.applicant.Applicant;
import java.util.List;

/**
 * Interface for selection strategies.
 */
public interface SelectionStrategy {

    /**
     * Apply selected strategy.
     */
    boolean strategy(Applicant applicant, List<String> skills);
}
