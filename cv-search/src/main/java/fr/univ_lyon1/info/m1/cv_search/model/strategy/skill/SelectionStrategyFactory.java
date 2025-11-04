package fr.univ_lyon1.info.m1.cv_search.model.strategy.skill;

import java.util.ArrayList;
import java.util.List;

/**
 * Factory class to create instances of {@link SelectionStrategy}.
 * <p>
 * This class provides methods to create a single strategy based on a type,
 * or a list of all available strategies. It cannot be instantiated.
 * </p>
 *
 * @see SelectionStrategy
 * @see SelectionType
 */
public final class SelectionStrategyFactory {

    private SelectionStrategyFactory() { }

    /**
     * Creates a {@link SelectionStrategy} instance based on the given type.
     *
     * @param type the type of strategy to create
     * @return the corresponding {@link SelectionStrategy} instance
     */
    public static SelectionStrategy create(final SelectionType type) {
        return switch (type) {
            case ALL_ABOVE_50 -> new AllAbove50Strategy();
            case AVERAGE_ABOVE_50 -> new AverageAbove50Strategy();
            case ALL_ABOVE_60 -> new AllAbove60Strategy();
            case ONE_ABOVE_70 -> new OneAbove70Strategy();
        };
    }

    /**
     * Creates a list containing one {@link SelectionStrategy} instance
     * for each type defined in {@link SelectionType}.
     *
     * @return a list of all available strategies
     */
    public static List<SelectionStrategy> createAll() {
        List<SelectionStrategy> list = new ArrayList<>();
        for (SelectionType type : SelectionType.values()) {
            list.add(create(type));
        }
        return list;
    }
}
