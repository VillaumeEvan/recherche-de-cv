package fr.univ_lyon1.info.m1.cv_search.view;


import fr.univ_lyon1.info.m1.cv_search.model.*;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.List;

public class View implements Observer {

    private HBox searchSkillsBox;
    private VBox resultBox;
    private ComboBox<SelectionStrategy> strategyBox;

    private Button submitButton;
    private Button searchButton;
    private TextField textField;

    @Override
    public void update(Model model) { // TODO : voir où le met
        System.out.println("updated");
    }

    /**
     * Create the main view of the application.
     */
    public View(final Stage stage, final int width, final int height) {
        // Name of window
        stage.setTitle("Search for CV");
        VBox root = new VBox();

        root.getChildren().add(createNewSkillWidget());
        root.getChildren().add(createCurrentSearchSkillsWidget());
        root.getChildren().add(createStrategyWidget());
        root.getChildren().add(createSearchWidget());
        root.getChildren().add(createResultsWidget());


        // Everything's ready: add it to the scene and display it
        Scene scene = new Scene(root, width, height);
        stage.setScene(scene);
        stage.show();
    }

    public void addSkillButton(String skillName, EventHandler<ActionEvent> removeHandler) {
        Button skillButton = new Button(skillName);
        skillButton.setOnAction(removeHandler);
        searchSkillsBox.getChildren().add(skillButton);
        textField.setText("");
        textField.requestFocus();
    }

    public void removeSkillButton(Button skillButton){
        searchSkillsBox.getChildren().remove(skillButton);
    }

    public void setOnAddSkill(EventHandler<ActionEvent> event) {
        submitButton.setOnAction(event);
        textField.setOnAction(event);
    }

    public void setOnSearch(EventHandler<ActionEvent> event) {
        searchButton.setOnAction(event);
    }

    public void setStrategies(List<SelectionStrategy> strategies, SelectionStrategy defaultStrategy) {
        strategyBox.getItems().addAll(strategies);
        strategyBox.setValue(defaultStrategy);
    }

    public String getNewSkillText(){
        return textField.getText().strip();
    }

    public SelectionStrategy getStrategy(){
        return strategyBox.getValue();
    }

    public List<String> getSkills(){
        List<String> skills = new ArrayList<>();
        for (Node skill : searchSkillsBox.getChildren()) {
            skills.add(((Button) skill).getText());
        }
        return skills;

    }

    public void clearResultBox(){
        resultBox.getChildren().clear();
    }

    public void addResultBox(String text){
        resultBox.getChildren().add(new Label(text));
    }





    /**
     * Create the text field to enter a new skill.
     */
    private Node createNewSkillWidget() {
        HBox newSkillBox = new HBox();
        Label labelSkill = new Label("Skill:");
        textField = new TextField();
        submitButton = new Button("Add skill");
        newSkillBox.getChildren().addAll(labelSkill, textField, submitButton);
        newSkillBox.setSpacing(10);
        return newSkillBox;
    }

    private Node createStrategyWidget() {
        strategyBox = new ComboBox<>();
        return new HBox(new Label("Strategy:"), strategyBox);
    }

    // TODO : createResultWidget

    private Node createCurrentSearchSkillsWidget() {
        searchSkillsBox = new HBox();
        return searchSkillsBox;
    }

    private Node createSearchWidget() {
        searchButton = new Button("Search");
        return searchButton;
    }

    /**
     * Create the widget showing the list of applicants.
     */
    private Node createResultsWidget() {
        resultBox = new VBox();
        return resultBox;
    }




}
