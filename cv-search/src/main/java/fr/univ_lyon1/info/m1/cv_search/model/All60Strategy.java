package fr.univ_lyon1.info.m1.cv_search.model;

import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;

public class All60Strategy implements TypeStrategy {
    @Override
    public boolean matches(Applicant cv, HBox searchSkillsBox) {
        for (Node skill : searchSkillsBox.getChildren()) {
            String skillName = ((Button)skill).getText();
            if (cv.getSkill(skillName) < 60){
                return false;
            }
        }
        return true;
    }

    public String toString(){ return "tout >= 60%"; }
}

