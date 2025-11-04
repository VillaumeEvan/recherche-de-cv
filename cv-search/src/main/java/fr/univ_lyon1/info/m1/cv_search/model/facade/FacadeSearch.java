package fr.univ_lyon1.info.m1.cv_search.model.facade;

import fr.univ_lyon1.info.m1.cv_search.model.Model;
import fr.univ_lyon1.info.m1.cv_search.model.strategy.SelectionStrategy;
import fr.univ_lyon1.info.m1.cv_search.view.View;

import java.util.List;

public class FacadeSearch {
    private Model model;

    public FacadeSearch() {
        this.model = Model.getInstance();
    }

    public void setStrategyFacade(SelectionStrategy currentStrategy){
        model.setStrategy(currentStrategy);
    }

    public void addSkillFacade(String skill){
        model.addSkill(skill);
    }

    public void removeSkillFacade(String button){
        model.removeSkill(button);
    }

    public void searchFacade(){
        model.search();
    }

    public void addObserverFacade(List<View> views){
        for (View view : views) {
            model.addObserver(view);
        }
    }








}
