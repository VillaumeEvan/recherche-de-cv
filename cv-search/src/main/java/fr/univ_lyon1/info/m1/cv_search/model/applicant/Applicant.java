package fr.univ_lyon1.info.m1.cv_search.model.applicant;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Applicant, i.e. person having a name and a list of (skill, score) pairs.
 */
public class Applicant {

    private Map<String, Integer> skills = new HashMap<>();
    private String name;
    private Map<String, Integer> years = new HashMap<>();
    private List<Works> works;

    public Map<String, Integer> getSkills() {
        return skills;
    }

    /**
     * Get the score for a given skill.
     */
    public int getSkill(final String skillName) {
        return skills.getOrDefault(skillName, 0);
    }

    /**
     * Assign score {@param value} to skill {@param skillName} for the current applicant.
     */
    public void setSkill(final String skillName, final int value) {
        skills.put(skillName, value);
    }

    /**
     * Returns the name of this applicant.
     *
     * @return the applicant's name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets or updates the name of this applicant.
     *
     * @param name the new name to set
     */
    public void setName(final String name) {
        this.name = name;
    }

    /**
     * Returns the number of years of experience the applicant has for a given skill.
     * <p>
     * If the applicant has no recorded experience for the specified skill, this method
     * returns 0.
     * </p>
     *
     * @param skill the name of the skill to query
     * @return the number of years of experience for the skill
     */
    public int getYear(final String skill) {
        return years.getOrDefault(skill, 0);
    }

    /**
     * Sets the number of years of experience for a given skill.
     *
     * @param skill the skill name
     * @param value the number of years of experience
     */
    public void setYear(final String skill, final int value) {
        years.put(skill, value);
    }

    public List<Works> getWorks() {
        return works;
    }

    public void setWorks(final List<Works> works) {
        this.works = works;
    }
}
