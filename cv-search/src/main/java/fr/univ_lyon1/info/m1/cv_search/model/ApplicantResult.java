package fr.univ_lyon1.info.m1.cv_search.model;

import fr.univ_lyon1.info.m1.cv_search.model.applicant.Applicant;
import fr.univ_lyon1.info.m1.cv_search.model.applicant.Works;

import java.util.Map;
import java.util.List;

/**
 * Represents the result of an applicant evaluation, including
 * a descriptive text and an average score.
 */
public class ApplicantResult {
    private final Applicant applicant;
    private final double average;
    private final Map<String, Integer> skillValues;
    private final Map<Works, List<String>> matchingWorks;

    /**
     * Creates a new ApplicantResult with the given text and average score.
     *
     * @param applicant applicant
     * @param avg evaluation average score
     * @param skillValues map of skills and their scores
     */
    public ApplicantResult(final Applicant applicant, final double avg,
                           final Map<String, Integer> skillValues,
                           final Map<Works, List<String>> matchingWorks) {
        this.applicant = applicant;
        this.average = avg;
        this.skillValues = skillValues;
        this.matchingWorks = matchingWorks;
    }

    /**
     * Returns the applicant's skill values.
     *
     * @return map of skills and their scores
     */
    public Map<String, Integer> getSkillsValues() {
        return skillValues;
    }

    /** Returns the average evaluation score.
     *
     * @return average score
     */
    public double getAverage() {
        return average;
    }

    public Applicant getApplicant() {
        return applicant;
    }

    public Map<Works, List<String>> getMatchingWorks() {
        return matchingWorks;
    }

    public Map<String, Integer> getSkillValues() {
        return skillValues;
    }
}
