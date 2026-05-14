package dao;

import lab14.Event;
import lab14.EventDAOImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class EventDAOImplTest {

    private EventDAOImpl dao;

    @BeforeEach
    void setUp() {
        // Перед кожним тестом — новий чистий DAO (порожній ArrayList)
        dao = new EventDAOImpl();
    }

    // add

    @Test
    void testAdd() {
        // Arrange
        Event event = new Event(1, "Концерт", "Київ", LocalDate.of(2026, 6, 1));

        // Act
        dao.add(event);

        // Assert
        List<Event> list = dao.getAll();
        assertEquals(1, list.size());
        assertEquals("Концерт", list.get(0).getName());
    }

    //getAll

    @Test
    void testGetAllReturnsNotNull() {
        // Assert — навіть порожній список не є null
        assertNotNull(dao.getAll());
    }

    @Test
    void testGetAllReturnsAllAdded() {
        // Arrange
        dao.add(new Event(1, "Подія 1", "Місце 1", LocalDate.now()));
        dao.add(new Event(2, "Подія 2", "Місце 2", LocalDate.now()));

        // Act
        List<Event> list = dao.getAll();

        // Assert
        assertEquals(2, list.size());
    }

    //update

    @Test
    void testUpdate() {
        // Arrange
        dao.add(new Event(1, "Стара назва", "Київ", LocalDate.of(2026, 1, 1)));

        // Act
        dao.update(new Event(1, "Нова назва", "Львів", LocalDate.of(2026, 5, 5)));

        // Assert
        List<Event> list = dao.getAll();
        assertEquals("Нова назва", list.get(0).getName());
        assertEquals("Львів", list.get(0).getPlace());
    }

    @Test
    void testUpdateNonExistentDoesNothing() {
        // Arrange
        dao.add(new Event(1, "Подія", "Місце", LocalDate.now()));

        // Act — оновлюємо неіснуючий id
        dao.update(new Event(999, "Інша", "Інше", LocalDate.now()));

        // Assert — список не змінився
        assertEquals(1, dao.getAll().size());
        assertEquals("Подія", dao.getAll().get(0).getName());
    }

    //delete

    @Test
    void testDelete() {
        // Arrange
        Event event = new Event(1, "Видалити мене", "Київ", LocalDate.now());
        dao.add(event);

        // Act
        dao.delete(event);

        // Assert
        assertTrue(dao.getAll().isEmpty());
    }

    @Test
    void testDeleteOnlyCorrectEvent() {
        // Arrange
        Event ev1 = new Event(1, "Подія 1", "Київ", LocalDate.now());
        Event ev2 = new Event(2, "Подія 2", "Львів", LocalDate.now());
        dao.add(ev1);
        dao.add(ev2);

        // Act
        dao.delete(ev1);

        // Assert
        List<Event> list = dao.getAll();
        assertEquals(1, list.size());
        assertEquals(2, list.get(0).getId());
    }
}