package fr.univ_lyon1.info.m1.cv_search.model.strategy;

import fr.univ_lyon1.info.m1.cv_search.model.strategy.skill.AllAbove50Strategy;
import fr.univ_lyon1.info.m1.cv_search.model.strategy.skill.AllAbove60Strategy;
import fr.univ_lyon1.info.m1.cv_search.model.strategy.skill.AverageAbove50Strategy;
import fr.univ_lyon1.info.m1.cv_search.model.strategy.skill.OneAbove70Strategy;
import fr.univ_lyon1.info.m1.cv_search.model.strategy.skill.SelectionType;
import fr.univ_lyon1.info.m1.cv_search.model.strategy.skill.SelectionStrategyFactory;
import fr.univ_lyon1.info.m1.cv_search.model.strategy.skill.SelectionStrategy;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SelectionStrategyFactoryTest {

    @Test
    void create() {
        // Vérifie que chaque type retourne la bonne classe
        assertInstanceOf(AllAbove50Strategy.class,
                SelectionStrategyFactory.create(SelectionType.ALL_ABOVE_50));
        assertInstanceOf(AverageAbove50Strategy.class,
                SelectionStrategyFactory.create(SelectionType.AVERAGE_ABOVE_50));
        assertInstanceOf(AllAbove60Strategy.class,
                SelectionStrategyFactory.create(SelectionType.ALL_ABOVE_60));
        assertInstanceOf(OneAbove70Strategy.class,
                SelectionStrategyFactory.create(SelectionType.ONE_ABOVE_70));
    }

    @Test
    void createAll() {
        List<SelectionStrategy> strategies = SelectionStrategyFactory.createAll();

        // Vérifie que la l--iste contient le même nombre de stratégies que de types
        assertEquals(SelectionType.values().length, strategies.size());

        // Vérifie que chaque type attendu est présent
        assertTrue(strategies.stream().anyMatch(s -> s instanceof AllAbove50Strategy));
        assertTrue(strategies.stream().anyMatch(s -> s instanceof AverageAbove50Strategy));
        assertTrue(strategies.stream().anyMatch(s -> s instanceof AllAbove60Strategy));
        assertTrue(strategies.stream().anyMatch(s -> s instanceof OneAbove70Strategy));
    }
}
