package fr.univ_lyon1.info.m1.cv_search.model.applicant;

import java.util.List;

/**
 * Represents a work experience of a candidate.
 */
public class Works {

    private String corp;
    private List<String> skill;
    private Integer years;

    /**
     * Creates a work experience entry.
     * @param corp   the corporation name
     * @param skill  list of skills used
     * @param years  the duration of this job
     */
    public Works(final String corp, final List<String> skill, final Integer years) {
        this.corp = corp;
        this.skill = skill;
        this.years = years;
    }

    /**
     * Get the corporation name.
     * @return the corporation name
     */
    public String getCorp() {
        return corp;
    }

    /**
     * Get the skills used during the experience.
     * @return the list of skills used
     */
    public List<String> getSkill() {
        return skill;
    }

    /**
     * Get the years of experience for a work.
     * @return the duration
     */
    public Integer getYears() {
        return years;
    }
}
