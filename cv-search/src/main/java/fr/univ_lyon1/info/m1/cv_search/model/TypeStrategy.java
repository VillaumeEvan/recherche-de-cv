package fr.univ_lyon1.info.m1.cv_search.model;

import javafx.scene.layout.HBox;

public interface TypeStrategy {
    boolean matches(Applicant cv, HBox searchSkillsBox );
    String toString();
}
