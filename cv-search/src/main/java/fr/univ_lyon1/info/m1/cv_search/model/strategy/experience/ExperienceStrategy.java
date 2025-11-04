package fr.univ_lyon1.info.m1.cv_search.model.strategy.experience;

import fr.univ_lyon1.info.m1.cv_search.model.applicant.Applicant;
import java.util.List;

/**
 * Interface for experience strategies.
 */
public interface ExperienceStrategy {

    /**
     * Apply selected strategy.
     */
    boolean strategy(Applicant applicant, List<String> skills);
}
