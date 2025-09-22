package fr.univ_lyon1.info.m1.cv_search.controller;

import fr.univ_lyon1.info.m1.cv_search.model.Applicant;
import fr.univ_lyon1.info.m1.cv_search.model.ApplicantList;
import fr.univ_lyon1.info.m1.cv_search.model.ApplicantListBuilder;
import fr.univ_lyon1.info.m1.cv_search.model.SelectionStrategy;
import fr.univ_lyon1.info.m1.cv_search.model.AllAbove50Strategy;
import fr.univ_lyon1.info.m1.cv_search.model.AllAbove60Strategy;
import fr.univ_lyon1.info.m1.cv_search.model.AverageAbove50Strategy;

import fr.univ_lyon1.info.m1.cv_search.model.Model;
import fr.univ_lyon1.info.m1.cv_search.view.View;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Button;
import javafx.stage.Stage;

public class Controller {

    private final Model model;
    private final View view;

    public Controller(Model model, View view) {
        this.model = model;
        this.view = view;

        view.setOnAddSkill(event -> addSkill());

    }

    public void addSkill() {
        String skill = view.getNewSkillText();
        if (skill.isEmpty()) {
            return;
        }

        view.addSkillButton(skill, event -> view.removeSkillButton((Button) event.getSource()));
    }


//    public void newSkillWidget(String text){
//                if (text.equals("")) {
//                    return; // Do nothing
//                }
//                View.addSkillButton(text);
//                Button skillBtn = new Button(text);
//                searchSkillsBox.getChildren().add(skillBtn);
//                skillBtn.setOnAction(new EventHandler<ActionEvent>() {
//                    @Override
//                    public void handle(final ActionEvent event) {
//                        searchSkillsBox.getChildren().remove(skillBtn);
//                    }
//                });
//
//                textField.setText("");
//                textField.requestFocus();
//            }
//        };
//        submitButton.setOnAction(skillHandler);
//        textField.setOnAction(skillHandler);
//
//    }
//

}
