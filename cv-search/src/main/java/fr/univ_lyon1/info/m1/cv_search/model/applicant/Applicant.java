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
     * @return the applicant's name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of this applicant.
     * @param name the new name to set
     */
    public void setName(final String name) {
        this.name = name;
    }

    /**
     * Returns the number of years of experience the applicant has for the skill selected.
     * @param skill the name of the skill to search
     * @return the number of years of experience
     */
    public int getYear(final String skill) {
        return years.getOrDefault(skill, 0);
    }

    /**
     * Sets the number of years of experience for the selected skill.
     * @param skill the skill name
     * @param value the number of years of experience
     */
    public void setYear(final String skill, final int value) {
        years.put(skill, value);
    }

    /**
     * Returns the works of this applicant.
     * @return the applicant's works
     */
    public List<Works> getWorks() {
        return works;
    }

    /**
     * Sets the list of works of this applicant.
     * @param works the new list of works
     */
    public void setWorks(final List<Works> works) {
        this.works = works;
    }

}
