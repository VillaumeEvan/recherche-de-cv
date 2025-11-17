package fr.univ_lyon1.info.m1.cv_search.model.applicant;

import java.util.List;

public class Works {

    private String corp;
    private List<String> skill;
    private Integer years;

    public Works(String corp, List<String> skill, Integer years) {
        this.corp = corp;
        this.skill = skill;
        this.years = years;
    }

    public String getCorp() {
        return corp;
    }

    public List<String> getSkill() {
        return skill;
    }

    public Integer getYears() {
        return years;
    }
}
