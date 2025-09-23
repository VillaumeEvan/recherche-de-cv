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
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Controller {

    private final Model model;
    private View view;

    public Controller(Model model, View view) {
        this.model = model;
        this.view = view;
    }

    public void initSet()
    {
        List<SelectionStrategy> strategies = new ArrayList<>(Arrays.asList(
            new AllAbove50Strategy(),
            new AverageAbove50Strategy(),
            new AllAbove60Strategy()
        ));

        view.setStrategies(strategies, strategies.getFirst());

        view.setOnAddSkill(event -> addSkill());
        view.setOnSearch(event -> search());
    }

    public void addSkill() {
        String skill = view.getNewSkillText();
        if (skill.isEmpty()) {
            return;
        }

        view.addSkillButton(skill, event -> view.removeSkillButton((Button) event.getSource()));
    }

    public void search(){
        SelectionStrategy selection = view.getStrategy();
        ApplicantList listApplicants = new ApplicantListBuilder(new File(".")).build();
        view.clearResultBox();
        List<String> skills = view.getSkills();
        for (Applicant applicant : listApplicants) {
            if (selection.strategy(applicant, skills)) {
                int sum = 0;

                for (String skill : skills) {
                    sum += applicant.getSkill(skill);
                }

                double avg = skills.isEmpty() ? 0 : (double) sum / skills.size();
                String text = applicant.getName() + " (Avg : " + avg + ")";

                view.addResultBox(text);

            }
        }

    }

}
