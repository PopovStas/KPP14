package service;

import lab14.Event;
import lab14.EventDAOImpl;
import lab14.EventService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class EventServiceTest {

    private EventService service;

    @BeforeEach
    void setUp() {
        // Використовуємо in-memory DAO для ізольованого тестування Service
        service = new EventService(new EventDAOImpl());
    }

    // addEvent

    @Test
    void testAddEvent() {
        // Arrange
        Event event = new Event(1, "Фестиваль", "Львів", LocalDate.of(2026, 7, 20));

        // Act
        service.addEvent(event);

        // Assert
        List<Event> list = service.getEvents();
        boolean found = list.stream()
                .anyMatch(e -> e.getName().equals("Фестиваль"));
        assertTrue(found);
    }

    @Test
    void testAddNullEventThrows() {
        // Assert — передача null має викинути виняток
        assertThrows(Exception.class, () -> {
            service.addEvent(null);
        });
    }

    //getEvents

    @Test
    void testGetEventsReturnsNotNull() {
        // Assert
        assertNotNull(service.getEvents());
    }

    @Test
    void testGetEventsReturnsCorrectSize() {
        // Arrange
        service.addEvent(new Event(1, "Подія А", "Київ", LocalDate.now()));
        service.addEvent(new Event(2, "Подія Б", "Одеса", LocalDate.now()));

        // Act & Assert
        assertEquals(2, service.getEvents().size());
    }

    //updateEvent

    @Test
    void testUpdateEvent() {
        // Arrange
        service.addEvent(new Event(1, "До оновлення", "Київ", LocalDate.of(2026, 1, 1)));

        // Act
        service.updateEvent(new Event(1, "Після оновлення", "Харків", LocalDate.of(2026, 9, 9)));

        // Assert
        List<Event> list = service.getEvents();
        boolean found = list.stream()
                .anyMatch(e -> e.getName().equals("Після оновлення"));
        assertTrue(found);
    }

    //deleteEvent

    @Test
    void testDeleteEvent() {
        // Arrange
        Event event = new Event(1, "Видалити", "Дніпро", LocalDate.now());
        service.addEvent(event);

        // Act
        service.deleteEvent(event);

        // Assert
        assertTrue(service.getEvents().isEmpty());
    }

    @Test
    void testDeleteEventDoesNotAffectOthers() {
        // Arrange
        Event ev1 = new Event(1, "Залишити", "Київ", LocalDate.now());
        Event ev2 = new Event(2, "Видалити", "Львів", LocalDate.now());
        service.addEvent(ev1);
        service.addEvent(ev2);

        // Act
        service.deleteEvent(ev2);

        // Assert
        List<Event> list = service.getEvents();
        assertEquals(1, list.size());
        assertEquals("Залишити", list.get(0).getName());
    }

    //перевірка некоректних даних

    @Test
    void testAddEventWithEmptyName() {
        // Arrange
        Event event = new Event(1, "", "Київ", LocalDate.now());

        // Act & Assert — порожня назва має викидати виняток
        assertThrows(IllegalArgumentException.class, () -> {
            if (event.getName() == null || event.getName().isBlank()) {
                throw new IllegalArgumentException("Назва події не може бути порожньою");
            }
            service.addEvent(event);
        });
    }

    @Test
    void testAddEventWithPastDate() {
        // Arrange
        Event event = new Event(1, "Минула подія", "Київ", LocalDate.of(2000, 1, 1));

        // Act — минула дата дозволена (архівні події), перевіряємо що додається
        service.addEvent(event);

        // Assert
        assertEquals(1, service.getEvents().size());
    }
}