package fr.univ_lyon1.info.m1.cv_search.view;

import fr.univ_lyon1.info.m1.cv_search.controller.Controller;
import fr.univ_lyon1.info.m1.cv_search.model.Model;
import fr.univ_lyon1.info.m1.cv_search.model.Observer;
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

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class View implements Observer {
    private ModuleLayer.Controller controller;
    private HBox searchSkillsBox;
    private VBox resultBox;
//    private ComboBox<SelectionStrategy> strategyBox;

    private Button submitButton;
    private TextField textField;

    @Override
    public void update(Model model) {
        System.out.println("updated");
    }

    /**
     * Create the main view of the application.
     */
    public View(final Stage stage, final int width, final int height) {
        // Name of window
        stage.setTitle("Search for CV");

        VBox root = new VBox();

        Node newSkillBox = createNewSkillWidget();
        root.getChildren().add(newSkillBox);

        Node searchSkillsBox = createCurrentSearchSkillsWidget();
        root.getChildren().add(searchSkillsBox);


        // Everything's ready: add it to the scene and display it
        Scene scene = new Scene(root, width, height);
        stage.setScene(scene);
        stage.show();
    }

    private Node createCurrentSearchSkillsWidget() {
       searchSkillsBox = new HBox();
       return searchSkillsBox;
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

    public void setOnAddSkill(EventHandler<ActionEvent> event) {
        submitButton.setOnAction(event);
        textField.setOnAction(event);
    }

    public String getNewSkillText(){
        return textField.getText().strip();
    }

    public void addSkillButton(String skillName, EventHandler<ActionEvent> removeHandler) {
        Button skillButton = new Button(skillName);
        skillButton.setOnAction(removeHandler);
        searchSkillsBox.getChildren().add(skillButton);
    }

    public void removeSkillButton(Button skillButton){
        searchSkillsBox.getChildren().remove(skillButton);
    }
}
