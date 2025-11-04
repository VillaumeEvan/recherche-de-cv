package fr.univ_lyon1.info.m1.cv_search.model.strategy.experience;



import java.util.ArrayList;
import java.util.List;

/**
 * Factory class to create instances of {@link ExperienceStrategy}.
 * <p>
 * This class provides methods to create a single strategy based on a type,
 * or a list of all available strategies. It cannot be instantiated.
 * </p>
 *
 * @see ExperienceStrategy
 * @see ExperienceLevel
 */
public final class ExperienceStrategyFactory {

    private ExperienceStrategyFactory() { }

    /**
     * Creates a {@link ExperienceStrategy} instance based on the given type.
     *
     * @param level the type of strategy to create
     * @return the corresponding {@link ExperienceStrategy} instance
     */
    public static ExperienceStrategy create(final ExperienceLevel level) {
        return switch (level) {
            case ABOVE_ONE -> new AboveOneYear();
            case ABOVE_THREE -> new AboveThreeYears();
            case ABOVE_FIVE -> new AboveFiveYears();
            case ABOVE_TEN -> new AboveTenYears();
        };
    }

    /**
     * Creates a list containing one {@link ExperienceStrategy} instance
     * for each type defined in {@link ExperienceLevel}.
     *
     * @return a list of all available strategies
     */
    public static List<ExperienceStrategy> createAll() {
        List<ExperienceStrategy> list = new ArrayList<>();
        for (ExperienceLevel level : ExperienceLevel.values()) {
            list.add(create(level));
        }
        return list;
    }
}
