package fr.univ_lyon1.info.m1.cv_search.model.facade;

import fr.univ_lyon1.info.m1.cv_search.model.strategy.skill.AllAbove50Strategy;
import fr.univ_lyon1.info.m1.cv_search.model.strategy.skill.SelectionStrategy;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

class FacadeSearchTest {

//    @BeforeAll
//    static void initToolkit() {
//        Platform.startup(() -> { });
//    }

    @Test
    void setStrategyFacade() {
        FacadeSearch facade = new FacadeSearch();
        SelectionStrategy strategy = new AllAbove50Strategy();
        assertDoesNotThrow(() -> facade.setStrategyFacade(strategy));
    }

    @Test
    void addSkillFacade() {
        FacadeSearch facade = new FacadeSearch();
        assertDoesNotThrow(() -> facade.addSkillFacade("Java"));
    }

    @Test
    void removeSkillFacade() {
        FacadeSearch facade = new FacadeSearch();
        facade.addSkillFacade("Python");
        assertDoesNotThrow(() -> facade.removeSkillFacade("Python"));
    }

    @Test
    void searchFacade() {
        FacadeSearch facade = new FacadeSearch();
        assertDoesNotThrow(facade::searchFacade);
    }

//    @Test
//    void addObserverFacade() throws InterruptedException {
//        CountDownLatch latch = new CountDownLatch(1);
//        FacadeSearch facade = new FacadeSearch();
//
//        Platform.runLater(() -> {
//            try {
//                Stage stage = new Stage();
//                View view = new View(stage, 400, 300);
//                List<View> views = List.of(view);
//                assertDoesNotThrow(() -> facade.addObserverFacade(views));
//            } finally {
//                latch.countDown();
//            }
//        });
//
//        // Attend la fin de l'exécution sur le thread JavaFX
//        assertTrue(latch.await(5, TimeUnit.SECONDS), "Timeout waiting for FX thread");
//    }
}
