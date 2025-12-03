package fr.univ_lyon1.info.m1.cv_search.model;

import fr.univ_lyon1.info.m1.cv_search.model.applicant.Applicant;
import fr.univ_lyon1.info.m1.cv_search.model.applicant.Works;

import java.util.Map;
import java.util.List;

/**
 * Represents the result of an applicant evaluation, including
 * an applicant, an average score, a skillValues map and a matchingWorks map.
 */
public class ApplicantResult {
    private final Applicant applicant;
    private final double average;
    private final Map<String, Integer> skillValues;
    private final Map<Works, List<String>> matchingWorks;

    /**
     * Creates a new ApplicantResult with the given
     * an applicant, an average score, a skillValues map and a matchingWorks map.
     * @param applicant applicant
     * @param avg evaluation average score
     * @param skillValues map of skills and their scores
     * @param matchingWorks map of the works and their skill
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
     * @return map of skills and their scores
     */
    public Map<String, Integer> getSkillsValues() {
        return skillValues;
    }

    /** Returns the average evaluation score.
     * @return average score
     */
    public double getAverage() {
        return average;
    }

    /** Returns the applicant.
     * @return applicant
     */
    public Applicant getApplicant() {
        return applicant;
    }

    /** Returns the list of work and their skill.
     * @return matchingWorks
     */
    public Map<Works, List<String>> getMatchingWorks() {
        return matchingWorks;
    }

    /** Returns the list of skill and their score.
     * @return skillValues
     */
    public Map<String, Integer> getSkillValues() {
        return skillValues;
    }
}
