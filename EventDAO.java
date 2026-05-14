package lab14;

import java.util.List;

public interface EventDAO {
    void add(Event event);
    List<Event> getAll();
    void update(Event event);
    void delete(Event event);
}
