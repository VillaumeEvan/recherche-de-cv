package fr.univ_lyon1.info.m1.cv_search.model;

import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;

public class Average50Strategy implements TypeStrategy {
    @Override
    public boolean matches(Applicant cv, HBox searchSkillsBox) {
        int tot = 0;
        int count = 0;
        for (Node skill : searchSkillsBox.getChildren()) {
            String skillName = ((Button)skill).getText();
            tot += cv.getSkill(skillName);
            count +=1 ;
        }
        int avg = tot/count;
        if (avg <= 50){
            return false;
        }
        return true;
    }

    public String toString(){ return "Moyenne >= 50%"; }
}

