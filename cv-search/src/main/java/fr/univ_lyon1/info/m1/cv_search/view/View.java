package fr.univ_lyon1.info.m1.cv_search.view;

import fr.univ_lyon1.info.m1.cv_search.model.Model;
import fr.univ_lyon1.info.m1.cv_search.model.Observer;

public class View implements Observer {
    @Override
    public void update(Model model) {
        System.out.println("updated");
    }
}
