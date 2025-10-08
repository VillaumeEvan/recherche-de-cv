package fr.univ_lyon1.info.m1.cv_search.view;

import fr.univ_lyon1.info.m1.cv_search.model.Model;
import fr.univ_lyon1.info.m1.cv_search.model.Observer;
import fr.univ_lyon1.info.m1.cv_search.model.event.Event;
import fr.univ_lyon1.info.m1.cv_search.model.event.EventType;
import fr.univ_lyon1.info.m1.cv_search.model.strategy.SelectionStrategy;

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
import java.util.Objects;
import java.util.function.Consumer;

import static fr.univ_lyon1.info.m1.cv_search.model.event.EventType.SKILL_REMOVED;

/**
 * The {@code View} class represents the graphical user interface of the application.
 * <p>
 * It follows the MVC pattern, implementing {@link Observer} to react to model changes.
 * The view is responsible for displaying components (widgets), handling user input,
 * and delegating actions to the {@code Controller}.
 * </p>
 */
public class View implements Observer {

    private HBox searchSkillsBox;
    private VBox resultBox;
    private Button submitButton;
    private Button searchButton;
    private TextField textField;
    private ComboBox<SelectionStrategy> strategyBox;

    private Consumer<String> removeSkillHandler;
    private Consumer<SelectionStrategy> changeStrategieHandler;

    /**
     * Updates the view when the observed {@link Model} changes.
     *
     * @param event the model instance that triggered the update
     */
    @Override
    public void update(final Event event) {
        switch (event.getType()) {

            case SKILL_ADDED -> {
                System.out.println("SKILL ADDED");
                addSkillButton((String) event.getData());
            }
            case SKILL_REMOVED -> {
                System.out.println("SKILL REMOVED");
                String skillName = (String) event.getData();
                Button removeButton = new Button();
                for (Node node : searchSkillsBox.getChildren()) {
                    if (node instanceof Button button && button.getText().equals(skillName)) {
                        removeButton = (Button) node;
                    }
                }

                removeSkillButton(removeButton);
            }
            case STRATEGY_CHANGED -> {
                System.out.println("STRATEGY CHANGED");
                SelectionStrategy newStrategy = (SelectionStrategy) event.getData();
                strategyBox.setValue(newStrategy);
            }
            case SEARCH -> {
                clearResultBox();
                addResultBox((String) event.getData());
            }
            default -> {
                System.out.println("default");
            }
        }
    }

    /**
     * Creates the main view of the application, initializes all widgets,
     * and displays them inside the given stage.
     *
     * @param stage  the main window of the JavaFX application
     * @param width  the window width
     * @param height the window height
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

    /**
     * Adds a button representing a skill in the search skills box.
     *
     * @param skillName     the name of the skill to display
     */
    public void addSkillButton(final String skillName) {
        Button skillButton = new Button(skillName);
        skillButton.setOnAction(e -> {
            if (removeSkillHandler != null) {
                removeSkillHandler.accept(skillButton.getText());
            }
        });

        searchSkillsBox.getChildren().add(skillButton);
        textField.setText("");
        textField.requestFocus();
    }

    /**
     * Removes a skill button from the search skills box.
     *
     * @param skillButton the button to remove
     */
    public void removeSkillButton(final Button skillButton) {
        searchSkillsBox.getChildren().remove(skillButton);
    }

    /**
     * Defines the action executed when a new skill is added (via button or Enter key).
     *
     * @param event the event handler for adding a skill
     */
    public void setOnAddSkill(final EventHandler<ActionEvent> event) {
        submitButton.setOnAction(event);
        textField.setOnAction(event);
    }

    public void setOnRemoveSkill(Consumer<String> handler) {
        this.removeSkillHandler = handler;
    }

    /**
     * Defines the action executed when the search button is clicked.
     *
     * @param event the event handler for search
     */
    public void setOnSearch(final EventHandler<ActionEvent> event) {
        searchButton.setOnAction(event);
    }

    /**
     * Sets the available selection strategies and defines the default one.
     *
     * @param strategies      the list of available strategies
     * @param defaultStrategy the default strategy to display
     */
    public void setStrategies(final List<SelectionStrategy> strategies,
                              final SelectionStrategy defaultStrategy) {
        strategyBox.getItems().addAll(strategies);
        strategyBox.setValue(defaultStrategy);

        strategyBox.setOnAction(event -> {
            if (changeStrategieHandler != null) {
                changeStrategieHandler.accept(strategyBox.getValue());
            }
        });
    }

    public void setOnChangeStrategie(Consumer<SelectionStrategy> handler){
        this.changeStrategieHandler = handler;
    }

    /**
     * Gets the text typed in the "new skill" text field.
     *
     * @return the trimmed text of the new skill
     */
    public String getNewSkillText() {
        return textField.getText().strip();
    }

    /**
     * Gets the currently selected selection strategy.
     *
     * @return the selected {@link SelectionStrategy}
     */
    public SelectionStrategy getStrategy() {
        return strategyBox.getValue();
    }

    /**
     * Gets the list of skills currently added by the user.
     *
     * @return a list of skill names
     */
    public List<String> getSkills() {
        List<String> skills = new ArrayList<>();

        for (Node skill : searchSkillsBox.getChildren()) {
            skills.add(((Button) skill).getText());
        }

        return skills;
    }

    /**
     * Clears the results box (used before displaying a new search result).
     */
    public void clearResultBox() {
        resultBox.getChildren().clear();
    }

    /**
     * Adds a new result (applicant) to the results box.
     *
     * @param text the text to display for the applicant
     */
    public void addResultBox(final String text) {
        resultBox.getChildren().add(new Label(text));
    }

    /**
     * Creates the widget for entering a new skill (label, text field, and button).
     *
     * @return the {@link Node} representing the widget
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

    /**
     * Creates the widget containing the strategy selection dropdown.
     *
     * @return the {@link Node} representing the widget
     */
    private Node createStrategyWidget() {
        strategyBox = new ComboBox<>();
        return new HBox(new Label("Strategy:"), strategyBox);
    }

    /**
     * Creates the container for the current list of skills added by the user.
     *
     * @return the {@link Node} representing the widget
     */
    private Node createCurrentSearchSkillsWidget() {
        searchSkillsBox = new HBox();
        return searchSkillsBox;
    }

    /**
     * Creates the search button widget.
     *
     * @return the {@link Node} representing the widget
     */
    private Node createSearchWidget() {
        searchButton = new Button("Search");
        return searchButton;
    }

    /**
     * Creates the results box widget for displaying applicants.
     *
     * @return the {@link Node} representing the widget
     */
    private Node createResultsWidget() {
        resultBox = new VBox();
        return resultBox;
    }
}
