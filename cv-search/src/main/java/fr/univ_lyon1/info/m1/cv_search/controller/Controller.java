package fr.univ_lyon1.info.m1.cv_search.controller;

import fr.univ_lyon1.info.m1.cv_search.model.Applicant;
import fr.univ_lyon1.info.m1.cv_search.model.ApplicantList;
import fr.univ_lyon1.info.m1.cv_search.model.ApplicantListBuilder;
import fr.univ_lyon1.info.m1.cv_search.model.SelectionStrategy;
import fr.univ_lyon1.info.m1.cv_search.model.AllAbove50Strategy;
import fr.univ_lyon1.info.m1.cv_search.model.AllAbove60Strategy;
import fr.univ_lyon1.info.m1.cv_search.model.AverageAbove50Strategy;

import fr.univ_lyon1.info.m1.cv_search.view.JfxView;
import javafx.stage.Stage;

public class Controller {
    /**
     * With javafx, start() is called when the application is launched.
     */
    public static void start(final Stage stage) throws Exception {
        new JfxView(stage, 600, 600);
    }
}
