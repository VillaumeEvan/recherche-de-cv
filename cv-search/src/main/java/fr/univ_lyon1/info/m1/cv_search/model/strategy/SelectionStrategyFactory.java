package fr.univ_lyon1.info.m1.cv_search.model.strategy;

import java.util.ArrayList;
import java.util.List;

public class SelectionStrategyFactory {

    public static SelectionStrategy create(SelectionType type) {
        return switch (type) {
            case ALL_ABOVE_50 -> new AllAbove50Strategy();
            case AVERAGE_ABOVE_50 -> new AverageAbove50Strategy();
            case ALL_ABOVE_60 -> new AllAbove60Strategy();
        };
    }

    public static List<SelectionStrategy> createAll() {
        List<SelectionStrategy> list = new ArrayList<>();
        for (SelectionType type : SelectionType.values()) {
            list.add(create(type));
        }
        return list;
    }

}
