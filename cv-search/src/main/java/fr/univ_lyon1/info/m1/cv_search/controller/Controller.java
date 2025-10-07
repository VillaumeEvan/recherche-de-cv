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

import javafx.scene.control.Button;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * The {@code Controller} class acts as the link between the {@link Model} and the {@link View}.
 * It manages user interactions from the view, applies strategies to the model,
 * and updates the view accordingly.
 */
public class Controller {

    private final Model model;
    private View view;

    /**
     * Creates a new Controller with the given model and view.
     *
     * @param model the application model containing the data
     * @param view  the view managing the UI
     */
    public Controller(final Model model, final View view) {
        this.model = model;
        this.view = view;
    }

    /**
     * Initializes the controller by setting up available selection strategies
     * and binding UI event handlers for skill addition and applicant search.
     */
    public void initSet() {
        List<SelectionStrategy> strategies = new ArrayList<>(Arrays.asList(
            new AllAbove50Strategy(),
            new AverageAbove50Strategy(),
            new AllAbove60Strategy()
        ));

        view.setStrategies(strategies, strategies.getFirst());
        view.setOnAddSkill(event -> addSkill());
        view.setOnSearch(event -> search());
    }

    /**
     * Adds a new skill from the input field to the view.
     * If the input is empty, nothing is added.
     * The skill is also linked to a button allowing its removal.
     */
    public void addSkill() {
        String skill = view.getNewSkillText();

        if (skill.isEmpty()) {
            return;
        }

        view.addSkillButton(skill, event -> view.removeSkillButton((Button) event.getSource()));
    }

    /**
     * Executes the applicant search using the currently selected strategy and
     * the list of required skills.
     * Results are displayed in the view along with the average skill score
     * of each matching applicant.
     */
    public void search() {
        SelectionStrategy selection = view.getStrategy();
        ApplicantList listApplicants = new ApplicantListBuilder(new File(".")).build();
        List<String> skills = view.getSkills();

        view.clearResultBox();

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
