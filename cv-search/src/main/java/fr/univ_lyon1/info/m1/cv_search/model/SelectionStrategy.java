package fr.univ_lyon1.info.m1.cv_search.model;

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
