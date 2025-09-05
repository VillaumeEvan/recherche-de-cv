package fr.univ_lyon1.info.m1.cv_search.model;

import fr.univ_lyon1.info.m1.cv_search.model.Applicant;
import java.util.List;

/**
 * Interface for selection strategies
 */

public interface SelectionStrategy {
    boolean strategy(Applicant applicant, List<String> skills);
}