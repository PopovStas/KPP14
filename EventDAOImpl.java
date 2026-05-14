package lab14;
import java.util.ArrayList;
import java.util.List;
public class EventDAOImpl implements EventDAO {
    private List<Event> events = new ArrayList<>();
    @Override
    public void add(Event event) {
        events.add(event);
    }
    @Override
    public List<Event> getAll() {
        return events;
    }
    @Override
    public void update(Event event) {
        // просте оновлення: шукаємо за id
        for (int i = 0; i < events.size(); i++) {
            if (events.get(i).getId() == event.getId()) {
                events.set(i, event);
                break;
            }
        }
    }
    @Override
    public void delete(Event event) {
        events.removeIf(e -> e.getId() == event.getId());
    }
}
