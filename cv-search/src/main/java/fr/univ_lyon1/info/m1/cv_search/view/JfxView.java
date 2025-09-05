package fr.univ_lyon1.info.m1.cv_search.view;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import fr.univ_lyon1.info.m1.cv_search.model.Applicant;
import fr.univ_lyon1.info.m1.cv_search.model.ApplicantList;
import fr.univ_lyon1.info.m1.cv_search.model.ApplicantListBuilder;
import fr.univ_lyon1.info.m1.cv_search.model.SelectionStrategy;
import fr.univ_lyon1.info.m1.cv_search.model.AllAbove50Strategy;
import fr.univ_lyon1.info.m1.cv_search.model.AllAbove60Strategy;
import fr.univ_lyon1.info.m1.cv_search.model.AverageAbove50Strategy;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ListCell;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;


/**
 * Main view of the application, implemented using JavaFX.
 */
public class JfxView {
    private HBox searchSkillsBox;
    private VBox resultBox;
    private ComboBox<SelectionStrategy> strategyBox;

    /**
     * Create the main view of the application.
     */
    public JfxView(final Stage stage, final int width, final int height) {
        // Name of window
        stage.setTitle("Search for CV");

        VBox root = new VBox();

        Node newSkillBox = createNewSkillWidget();
        root.getChildren().add(newSkillBox);

        Node searchSkillsBox = createCurrentSearchSkillsWidget();
        root.getChildren().add(searchSkillsBox);

        // https://openjfx.io/javadoc/21/javafx.controls/javafx/scene/control/ComboBox.html

        HBox selectionBox = new HBox();
        Label labelStrategy = new Label("Strategy:");

        strategyBox = new ComboBox<>();
        strategyBox.getItems().addAll(
            new AllAbove50Strategy(),
            new AllAbove60Strategy(),
            new AverageAbove50Strategy()
        );

        strategyBox.setCellFactory(param -> {
            return new ListCell<>()
            {
                @Override
                protected void updateItem(SelectionStrategy item, boolean empty) {
                    super.updateItem(item, empty);
                    setText(empty || item == null ? null : item.toString());
                }
            };
        });

        strategyBox.getSelectionModel().selectFirst(); // default selection

        selectionBox.getChildren().addAll(labelStrategy, strategyBox);
        root.getChildren().add(selectionBox);

        Node search = createSearchWidget();
        root.getChildren().add(search);

        Node resultBox = createResultsWidget();
        root.getChildren().add(resultBox);

        // Everything's ready: add it to the scene and display it
        Scene scene = new Scene(root, width, height);
        stage.setScene(scene);
        stage.show();
    }


    /**
     * Create the text field to enter a new skill.
     */
    private Node createNewSkillWidget() {
        HBox newSkillBox = new HBox();
        Label labelSkill = new Label("Skill:");
        TextField textField = new TextField();
        Button submitButton = new Button("Add skill");
        newSkillBox.getChildren().addAll(labelSkill, textField, submitButton);
        newSkillBox.setSpacing(10);

        EventHandler<ActionEvent> skillHandler = new EventHandler<ActionEvent>() {
            @Override
            public void handle(final ActionEvent event) {
                String text = textField.getText().strip();
                if (text.equals("")) {
                    return; // Do nothing
                }

                Button skillBtn = new Button(text);
                searchSkillsBox.getChildren().add(skillBtn);
                skillBtn.setOnAction(new EventHandler<ActionEvent>() {
                    @Override
                    public void handle(final ActionEvent event) {
                        searchSkillsBox.getChildren().remove(skillBtn);
                    }
                });

                textField.setText("");
                textField.requestFocus();
            }
        };
        submitButton.setOnAction(skillHandler);
        textField.setOnAction(skillHandler);
        return newSkillBox;
    }

    /**
     * Create the widget showing the list of applicants.
     */
    private Node createResultsWidget() {
        resultBox = new VBox();
        return resultBox;
    }

    /**
     * Create the widget used to trigger the search.
     */
    private Node createSearchWidget()
    {
        Button search = new Button("Search");
        search.setOnAction(event ->
        {
            SelectionStrategy selection = strategyBox.getSelectionModel().getSelectedItem();
            ApplicantList listApplicants = new ApplicantListBuilder(new File(".")).build();
            resultBox.getChildren().clear();

            List<String> skills = new ArrayList<>();
            for (Node skill : searchSkillsBox.getChildren()) {
                skills.add(((Button) skill).getText());
            }

            for (Applicant applicant : listApplicants)
            {
                if (selection.strategy(applicant, skills))
                {
                    int sum = 0;

                    for (String skill : skills) {
                        sum += applicant.getSkill(skill);
                    }

                    double avg = skills.isEmpty() ? 0 : (double) sum / skills.size();
                    String text = applicant.getName() + " (Avg : " + avg + ")";

                    resultBox.getChildren().add(new Label(text));
                }
            }
        });

        return search;
    }
    
    /**
     * Create the widget showing the list of skills currently searched
     * for.
     */
    private Node createCurrentSearchSkillsWidget() {
        searchSkillsBox = new HBox();
        return searchSkillsBox;
    }
}