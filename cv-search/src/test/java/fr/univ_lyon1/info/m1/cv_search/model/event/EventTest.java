package fr.univ_lyon1.info.m1.cv_search.model.event;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class EventTest {

    @Test
    void getType() {
        Event event = new Event(EventType.SKILL_ADDED, "Java");
        EventType result = event.getType();
        assertEquals(EventType.SKILL_ADDED, result,
                "Le type d'événement doit être SKILL_ADDED");
    }

    @Test
    void getData() {
        String expectedData = "Nouvelle compétence";
        Event event = new Event(EventType.SKILL_ADDED, expectedData);
        assertEquals(expectedData, event.getData(),
                "Les données associées doivent correspondre à celles fournies");

        Event nullEvent = new Event(EventType.SEARCH, null);
        assertNull(nullEvent.getData(),
                "Les données doivent être null lorsque aucune donnée n'est fournie");
    }
}
