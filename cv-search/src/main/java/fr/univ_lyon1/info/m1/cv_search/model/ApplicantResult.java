package fr.univ_lyon1.info.m1.cv_search.model;

import java.util.Map;

/**
 * Represents the result of an applicant evaluation, including
 * a descriptive text and an average score.
 */
public class ApplicantResult {

    private final String text;
    private final double average;
    private final Map<String, Integer> skillValues;


    /**
     * Creates a new ApplicantResult with the given text and average score.
     *
     * @param text    descriptive result text
     * @param avg evaluation average score
     * @param skillValues map of skills and their scores
     */
    public ApplicantResult(final String text,
                           final double avg, final Map<String, Integer> skillValues) {
        this.text = text;
        this.average = avg;
        this.skillValues = skillValues;
    }

    /**
     * Returns the applicant's skill values.
     *
     * @return map of skills and their scores
     */
    public Map<String, Integer> getSkillsValues() {
        return skillValues;
    }

    /**
     * Returns the descriptive result text.
     *
     * @return result text
     */
    public String getText() {
        return text;
    }

    /** Returns the average evaluation score.
     *
     * @return average score
     */
    public double getAverage() {
        return average;
    }
}
