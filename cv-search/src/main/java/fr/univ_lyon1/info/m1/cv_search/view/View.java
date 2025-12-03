package fr.univ_lyon1.info.m1.cv_search.view;

import fr.univ_lyon1.info.m1.cv_search.model.ApplicantResult;
import fr.univ_lyon1.info.m1.cv_search.model.Observer;
import fr.univ_lyon1.info.m1.cv_search.model.applicant.Works;
import fr.univ_lyon1.info.m1.cv_search.model.event.Event;
import fr.univ_lyon1.info.m1.cv_search.model.strategy.experience.ExperienceStrategy;
import fr.univ_lyon1.info.m1.cv_search.model.strategy.skill.SelectionStrategy;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.geometry.Side;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.chart.PieChart;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;


/**
 * This class represents the graphical user interface of the application.
 */
public class View implements Observer {

    private HBox searchSkillsBox;
    private VBox resultBox;
    private Button submitButton;
    private Button searchButton;
    private Button themeButton;
    private TextField textField;
    private ComboBox<SelectionStrategy> strategyBox;
    private ComboBox<ExperienceStrategy> experienceBox;
    private boolean darkMode = false;
    private Scene scene;

    private Consumer<String> removeSkillHandler;
    private Consumer<SelectionStrategy> changeStrategieHandler;
    private Consumer<ExperienceStrategy> changeExperienceHandler;

    /**
     * Updates the view when the changes are observed.
     * @param event the model instance that triggered the update
     */
    @Override
    public void update(final Event event) {
        switch (event.getType()) {

            case SKILL_ADDED -> {
                addSkillButton((String) event.getData());
            }
            case SKILL_REMOVED -> {
                String skillName = (String) event.getData();
                HBox removeBox = new HBox();
                for (Node node : searchSkillsBox.getChildren()) {
                    if (node instanceof HBox box) {
                        for (Node child : box.getChildren()) {
                            if (child instanceof Label label && label.getText().equals(skillName)) {
                                removeBox = (HBox) node;
                            }
                        }
                    }

                }

                removeSkillButton(removeBox);
            }
            case STRATEGY_CHANGED -> {
                SelectionStrategy newStrategy = (SelectionStrategy) event.getData();
                strategyBox.setValue(newStrategy);
            }
            case SEARCH -> {
                clearResultBox();
                addResultBox((List<ApplicantResult>) event.getData());
            }
            case EXPERIENCE_CHANGED -> {
                ExperienceStrategy newExperience = (ExperienceStrategy) event.getData();
                experienceBox.setValue(newExperience);
            }
            case CHANGE_THEME -> {
                setTheme(scene);
            }
            default -> {
            }
        }
    }

    /**
     * Creates the view of the application, set up all widgets, and displays them.
     * @param stage  the main window of the JavaFX application
     * @param width  the window width
     * @param height the window height
     */
    public View(final Stage stage, final int width, final int height) {
        // Name of window
        stage.setTitle("Search for CV");
        VBox root = new VBox(10);

        root.getChildren().add(createDarkModeButton());

        HBox searchSkillsBox = new HBox(20);
        searchSkillsBox.setAlignment(Pos.CENTER);


        VBox skillBox = new VBox(10);
        skillBox.getStyleClass().add("vbox");

        skillBox.getChildren().add(createNewSkillWidget());
        skillBox.getChildren().add(createCurrentSearchSkillsWidget());

        VBox selectionBox = new VBox(30);
        selectionBox.getStyleClass().add("vbox");

        selectionBox.getChildren().add(createStrategyWidget());
        selectionBox.getChildren().add(createExperienceWidget());

        searchSkillsBox.getChildren().addAll(skillBox, selectionBox);

        root.getChildren().add(searchSkillsBox);
        root.getChildren().add(createSearchWidget());
        root.getChildren().add(createResultsWidget());

        // Everything's ready: add it to the scene and display it
        scene = new Scene(root, width, height);
        setTheme(scene);
        stage.setScene(scene);
        stage.show();
    }

    /**
     * Adds a button representing a skill in the search skills box.
     * @param skillName the name of the skill
     */
    public void addSkillButton(final String skillName) {
        HBox box = new HBox();
        box.setAlignment(Pos.BASELINE_CENTER);
        box.getStyleClass().add("hbox");


        Label label = new Label(skillName);

        Button button = new Button("x");

        button.setOnAction(e -> {
            if (removeSkillHandler != null) {
                removeSkillHandler.accept(label.getText());
            }
        });

        box.getChildren().addAll(label, button);

        searchSkillsBox.getChildren().add(box);
        textField.setText("");
        textField.requestFocus();
    }

    /**
     * Removes a skill button from the search skills box.
     * @param boxButton the button to remove
     */
    public void removeSkillButton(final HBox boxButton) {
        searchSkillsBox.getChildren().remove(boxButton);
    }

    /**
     * Sets the action executed when a new skill is added.
     * @param event the event handler for adding a skill
     */
    public void setOnAddSkill(final EventHandler<ActionEvent> event) {
        submitButton.setOnAction(event);
        textField.setOnAction(event);
    }

    /**
     * Sets the action executed when a new skill is removed.
     * @param handler the event handler for removing a skill
     */
    public void setOnRemoveSkill(final Consumer<String> handler) {
        this.removeSkillHandler = handler;
    }

    /**
     * Sets the action executed when the search button is clicked.
     * @param event the event handler for search
     */
    public void setOnSearch(final EventHandler<ActionEvent> event) {
        searchButton.setOnAction(event);
    }

    /**
     * Sets the available selection strategies.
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

    /**
     * Sets the experience strategy combobox with available strategies.
     * @param experiences list of available experience strategies
     * @param defaultExperience strategy selected by default
     */
    public void setExperienceBox(final List<ExperienceStrategy> experiences,
                                 final ExperienceStrategy defaultExperience) {
        experienceBox.getItems().addAll(experiences);
        experienceBox.setValue(defaultExperience);

        experienceBox.setOnAction(event -> {
            if (changeExperienceHandler != null) {
                changeExperienceHandler.accept(experienceBox.getValue());
            }
        });
    }

    /**
     * Sets the handler to be executed when the selection strategy changes.
     * @param handler a consumer that receives the new SelectionStrategy
     */
    public void setOnChangeStrategie(final Consumer<SelectionStrategy> handler) {
        this.changeStrategieHandler = handler;
    }

    /**
     * Sets the handler to be executed when the experience strategy changes.
     * @param handler a consumer that receives the new ExperienceStrategy
     */
    public void setOnChangeExperience(final Consumer<ExperienceStrategy> handler) {
        this.changeExperienceHandler = handler;
    }

    /**
     * Gets the text typed in the "new skill" text field.
     * @return the trimmed text of the new skill
     */
    public String getNewSkillText() {
        return textField.getText().strip();
    }

    /**
     * Gets the currently selected selection strategy.
     *
     * @return the selected SelectionStrategy
     */
    public SelectionStrategy getStrategy() {
        return strategyBox.getValue();
    }

    /**
     * Gets the list of skills currently added by the user.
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
     * Displays a list of applicant results in the results box.
     * Each applicant is shown in a label colored by score:
     * green ≥70, orange ≥50, red <50.
     * @param result list of ApplicantResult to display
     */
    public void addResultBox(final List<ApplicantResult> result) {

        VBox box = new VBox();

        for (ApplicantResult r : result) {
            HBox personBox = new HBox();
            personBox.setSpacing(5);
            personBox.setStyle("-fx-border-color: black;");

            VBox textBox = new VBox();
            Label label = new Label(formatApplicantDisplay(r));
            Double score = r.getAverage();

            // Couleur selon la note
            if (score >= 75) {
                label.setStyle("-fx-text-fill: green;");
            } else if (score >= 65) {
                label.setStyle("-fx-text-fill: orange;");
            } else {
                label.setStyle("-fx-text-fill: red;");
            }

            textBox.getChildren().add(label);
            textBox.setAlignment(Pos.CENTER);

            VBox diagramBox = new VBox();
            PieChart chart = new PieChart();

            Map<String, Integer> skillMap = r.getSkillsValues();

            for (Map.Entry<String, Integer> entry : skillMap.entrySet()) {
                chart.getData().add(new PieChart.Data(entry.getKey(), entry.getValue()));
            }

            chart.setPrefSize(200, 200);
            chart.setLabelsVisible(false);
            chart.setLabelLineLength(10);
            chart.setLegendSide(Side.LEFT);
            HBox.setHgrow(diagramBox, Priority.ALWAYS);
            diagramBox.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
            chart.setMaxSize(Double.MAX_VALUE / 2, Double.MAX_VALUE / 2);

            diagramBox.getChildren().add(chart);

            personBox.getChildren().addAll(textBox, diagramBox);

            box.getChildren().add(personBox);
        }

        ScrollPane scrollPane = new ScrollPane(box);
        scrollPane.setFitToWidth(true);
        resultBox.getChildren().add(scrollPane);

    }

    /**
     * Formats the display output for a given applicant result.
     * @param result the applicant result containing applicant data, average score,
     * and matching work experiences
     * @return a formatted string representing the applicant's information
     */
    private String formatApplicantDisplay(final ApplicantResult result) {
        if (result.getMatchingWorks().isEmpty() && result.getAverage() == 0) {
            return "";
        }

        StringBuilder sb = new StringBuilder();
        sb.append("\n").append(result.getApplicant().getName())
                .append(" (Avg : ")
                .append(String.format("%.2f", result.getAverage()))
                .append(") :");

        for (Map.Entry<Works, List<String>> entry : result.getMatchingWorks().entrySet()) {
            Works work = entry.getKey();
            List<String> skills = entry.getValue();

            sb.append("\n     - ")
                    .append(work.getCorp())
                    .append(" : ")
                    .append(work.getYears())
                    .append(" years (")
                    .append(String.join(",", skills))
                    .append(")");
        }
        return sb.toString();
    }

    /**
     * Creates the widget for entering a new skill (label, text field, and button).
     * @return the Node representing the widget
     */
    private Node createNewSkillWidget() {
        HBox newSkillBox = new HBox();
        newSkillBox.setAlignment(Pos.CENTER);
        Label labelSkill = new Label("Skill:");

        textField = new TextField();
        submitButton = new Button("Add skill");

        newSkillBox.getChildren().addAll(labelSkill, textField, submitButton);
        newSkillBox.setSpacing(10);

        return newSkillBox;
    }

    /**
     * Creates the widget containing the strategy selection dropdown.
     * @return the Node representing the widget
     */
    private Node createStrategyWidget() {
        strategyBox = new ComboBox<>();
        return new HBox(new Label("Strategy:"), strategyBox);
    }

    private Node createExperienceWidget() {
        experienceBox = new ComboBox<>();
        return new HBox(new Label("Experience:"), experienceBox);
    }

    /**
     * Creates the container for the current list of skills added by the user.
     * @return the Node representing the widget
     */
    private Node createCurrentSearchSkillsWidget() {
        searchSkillsBox = new HBox();
        return searchSkillsBox;
    }

    /**
     * Creates the search button widget.
     * @return the Node representing the widget
     */
    private Node createSearchWidget() {
        HBox hBox = new HBox();
        searchButton = new Button("Search");
        hBox.getChildren().addAll(searchButton);
        hBox.setAlignment(Pos.CENTER);
        return hBox;
    }

    /**
     * Creates the results box widget for displaying applicants.
     * @return the Node representing the widget
     */
    private Node createResultsWidget() {
        resultBox = new VBox();
        return resultBox;
    }

    /**
     * Creates a button to toggle dark mode and places it inside a right-aligned VBox.
     * @return a Node containing the dark mode button
     */
    private Node createDarkModeButton() {
        VBox vBox = new VBox();
        vBox.setAlignment(Pos.CENTER_RIGHT);

        themeButton = new Button("Dark Mode");
        vBox.getChildren().add(themeButton);
        return vBox;
    }

    /**
     * Toggles the application's theme between dark and light by updating the scene's stylesheet.
     * @param scene the Scene whose stylesheet will be updated
     */
    private void setTheme(final Scene scene) {
        scene.getStylesheets().clear();

        if (darkMode) {
            scene.getStylesheets().add(getClass().getResource("/dark.css").toExternalForm());
            themeButton.setText("Light Mode");
        } else {
            scene.getStylesheets().add(getClass().getResource("/light.css").toExternalForm());
            themeButton.setText("Dark Mode");
        }


        darkMode = !darkMode;
    }

    /**
     * Sets the action to be performed when the dark mode button is clicked.
     * @param event the EventHandler triggered on button click
     */
    public void setDarkMode(final EventHandler<ActionEvent> event) {
        themeButton.setOnAction(event);
    }

}
