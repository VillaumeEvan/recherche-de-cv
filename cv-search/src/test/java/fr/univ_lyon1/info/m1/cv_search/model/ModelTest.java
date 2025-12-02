package fr.univ_lyon1.info.m1.cv_search.model;

import fr.univ_lyon1.info.m1.cv_search.model.applicant.Works;
import fr.univ_lyon1.info.m1.cv_search.model.event.Event;
import fr.univ_lyon1.info.m1.cv_search.model.event.EventType;
import fr.univ_lyon1.info.m1.cv_search.model.applicant.Applicant;
import fr.univ_lyon1.info.m1.cv_search.model.strategy.experience.AboveOneYear;
import fr.univ_lyon1.info.m1.cv_search.model.strategy.skill.AllAbove50Strategy;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class ModelTest {

    private Model model;
    private TestObserver observer;

    // Observer minimal pour capturer les événements
    static class TestObserver implements Observer {
        private Event lastEvent;
        @Override
        public void update(final Event event) {
            lastEvent = event;
        }
    }

    @BeforeEach
    void setup() throws Exception {
        // Réinitialise le singleton pour chaque test
        java.lang.reflect.Field instanceField = Model.class.getDeclaredField("instance");
        instanceField.setAccessible(true);
        instanceField.set(null, null);

        model = Model.getInstance();
        observer = new TestObserver();
        model.addObserver(observer);
    }


    @Test
    void getInstance() {
        assertSame(model, Model.getInstance());
    }

    @Test
    void getApplicants() {
        assertNotNull(model.getApplicants());
    }

    @Test
    void getAverage() {
        Applicant a = new Applicant();
        a.setName("Alice");
        a.setSkill("Java", 80);
        a.setSkill("Python", 60);
        a.setYear("Java", 3);
        a.setYear("Python", 5);

        List<String> list = new ArrayList<>();
        list.add("Java");
        list.add("Python");
        Works work = new Works("Google", list, 10);
        List<Works> works = new ArrayList<>();
        works.add(work);
        a.setWorks(works);

        ApplicantResult result = model.getAverage(a, new AllAbove50Strategy(),
                new AboveOneYear(), List.of("Java", "Python"));

        assertNotNull(result, "Le résultat ne devrait pas être null pour des critères valides");
        assertEquals("Alice", result.getApplicant().getName());
        assertEquals(70.0, result.getAverage());
    }

    @Test
    void setStrategy() {
        AllAbove50Strategy strategy = new AllAbove50Strategy();
        model.setStrategy(strategy);
        assertEquals(EventType.STRATEGY_CHANGED, observer.lastEvent.getType());
        assertEquals(strategy, observer.lastEvent.getData());
    }

    @Test
    void addObserver() {
        TestObserver extra = new TestObserver();
        model.addObserver(extra);
        model.addSkill("C++");
        assertNotNull(extra.lastEvent);
    }

    @Test
    void removeObserver() {
        TestObserver extra = new TestObserver();
        model.addObserver(extra);
        model.removeObserver(extra);
        extra.lastEvent = null;
        model.addSkill("Go");
        assertNull(extra.lastEvent);
    }

    @Test
    void addSkill() {
        model.addSkill("JavaScript");
        assertEquals(EventType.SKILL_ADDED, observer.lastEvent.getType());
        assertEquals("JavaScript", observer.lastEvent.getData());
    }

    @Test
    void removeSkill() {
        model.addSkill("Ruby");
        observer.lastEvent = null;
        model.removeSkill("Ruby");
        assertEquals(EventType.SKILL_REMOVED, observer.lastEvent.getType());
        assertEquals("Ruby", observer.lastEvent.getData());
    }

    @Test
    void search() {
        Applicant a = new Applicant();
        a.setName("Bob");
        a.setSkill("Java", 80);
        a.setSkill("Python", 90);

        // On ne peut pas ajouter directement à la liste interne
        // On teste simplement que la notification est envoyée
        model.setStrategy(new AllAbove50Strategy());
        model.addSkill("Java");
        model.search();
        assertEquals(EventType.SEARCH, observer.lastEvent.getType());
    }

    @Test
    void notifyObservers() {
        Event e = new Event(EventType.SEARCH, "Test");
        model.notifyObservers(e);
        assertEquals(EventType.SEARCH, observer.lastEvent.getType());
        assertEquals("Test", observer.lastEvent.getData());
    }
}
