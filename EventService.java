package lab14;

import java.util.List;

public class EventService {
    private EventDAO dao;

    public EventService(EventDAO dao) {
        this.dao = dao;
    }

    public void addEvent(Event event) { dao.add(event); }
    public List<Event> getEvents() { return dao.getAll(); }
    public void updateEvent(Event event) { dao.update(event); }
    public void deleteEvent(Event event) { dao.delete(event); }
}
