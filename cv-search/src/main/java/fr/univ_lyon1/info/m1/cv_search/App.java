package fr.univ_lyon1.info.m1.cv_search;

import fr.univ_lyon1.info.m1.cv_search.controller.Controller;
import fr.univ_lyon1.info.m1.cv_search.model.Model;
import fr.univ_lyon1.info.m1.cv_search.view.View;
import javafx.application.Application;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.List;

/**
 * Main class for the application (structure imposed by JavaFX).
 */
public class App extends Application {
    /**
     * With javafx, start() is called when the application is launched.
     */
    @Override
    public void start(final Stage stage) throws Exception {
        Model model = new Model();
        List<View> views = new ArrayList<View>();
        View view = new View(stage, 600, 600);
        View view2 = new View(new Stage(), 400, 400);
        views.add(view);
        views.add(view2);
        Controller controller = new Controller(model, views);
        controller.initSet();
    }

    /**
     * A main method in case the user launches the application using
     * App as the main class.
     */
    public static void main(final String[] args) {
        Application.launch(args);
    }
}
