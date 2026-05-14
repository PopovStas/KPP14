package dao;

import lab14.DBUtil;
import lab14.Event;
import lab14.MeetingDAOImpl;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.sql.Connection;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MeetingDAOImplTest {

    private MeetingDAOImpl dao;

    @BeforeEach
    void setUp() {
        dao = new MeetingDAOImpl();
    }

    @AfterEach
    void cleanDatabase() {
        // Після кожного тесту очищаємо таблицю для незалежності тестів
        try (Connection conn = DBUtil.getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.executeUpdate("DELETE FROM meetings");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //add

    @Test
    void testAdd() {
        // Arrange
        Event event = new Event(0, "JUnit Зустріч", "Київ", LocalDate.of(2026, 6, 15));

        // Act
        dao.add(event);

        // Assert
        List<Event> list = dao.getAll();
        boolean found = list.stream()
                .anyMatch(e -> e.getName().equals("JUnit Зустріч"));
        assertTrue(found);
    }

    //getAll

    @Test
    void testGetAllReturnsNotNull() {
        // Assert
        assertNotNull(dao.getAll());
    }

    //update

    @Test
    void testUpdate() {
        // Arrange
        dao.add(new Event(0, "Стара назва", "Київ", LocalDate.of(2026, 1, 1)));
        List<Event> list = dao.getAll();
        Event last = list.get(list.size() - 1);

        // Act
        last.setName("Оновлена назва");
        last.setPlace("Одеса");
        dao.update(last);

        // Assert
        List<Event> updated = dao.getAll();
        boolean found = updated.stream()
                .anyMatch(e -> e.getName().equals("Оновлена назва"));
        assertTrue(found);
    }

    //delete

    @Test
    void testDelete() {
        // Arrange
        dao.add(new Event(0, "Видалити", "Харків", LocalDate.of(2026, 3, 10)));
        List<Event> list = dao.getAll();
        Event last = list.get(list.size() - 1);

        // Act
        dao.delete(last);

        // Assert
        List<Event> after = dao.getAll();
        boolean exists = after.stream()
                .anyMatch(e -> e.getId() == last.getId());
        assertFalse(exists);
    }
}