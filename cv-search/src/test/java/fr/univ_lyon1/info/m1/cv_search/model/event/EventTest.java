package fr.univ_lyon1.info.m1.cv_search.model.event;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class EventTest {

    @Test
    void getType() {
        // Arrange
        Event event = new Event(EventType.SKILL_ADDED, "Java");

        // Act
        EventType result = event.getType();

        // Assert
        assertEquals(EventType.SKILL_ADDED, result,
                "Le type d'événement doit être SKILL_ADDED");
    }

    @Test
    void getData() {
        // Test avec donnée non nulle
        String expectedData = "Nouvelle compétence";
        Event event = new Event(EventType.SKILL_ADDED, expectedData);
        assertEquals(expectedData, event.getData(),
                "Les données associées doivent correspondre à celles fournies");

        // Test avec donnée nulle
        Event nullEvent = new Event(EventType.SEARCH, null);
        assertNull(nullEvent.getData(),
                "Les données doivent être null lorsque aucune donnée n'est fournie");
    }
}
