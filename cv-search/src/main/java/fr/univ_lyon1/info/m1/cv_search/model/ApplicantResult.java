package fr.univ_lyon1.info.m1.cv_search.model;

/**
 * Represents the result of an applicant evaluation, including
 * a descriptive text and an average score.
 */
public class ApplicantResult {

    private String text;
    private double average;

    /**
     * Creates a new ApplicantResult with the given text and average score.
     *
     * @param text    descriptive result text
     * @param average evaluation average score
     */
    public ApplicantResult(final String text, final double average) {
        this.text = text;
        this.average = average;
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
