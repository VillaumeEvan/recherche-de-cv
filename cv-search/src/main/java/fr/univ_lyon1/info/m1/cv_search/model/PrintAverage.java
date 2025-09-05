package fr.univ_lyon1.info.m1.cv_search.model;

import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;

public class PrintAverage {

    public static int average(Applicant cv, HBox searchSkillsBox){
        int sum = 0;
        int count = 0;
        for (Node skill : searchSkillsBox.getChildren()) {
            String skillName = ((Button)skill).getText();
            sum += cv.getSkill(skillName);
            count++;
            }
        return sum/count;
        }
    }

