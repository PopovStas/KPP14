package lab14;

import java.time.LocalDate;

public class Event {
    private int id;
    private String name;
    private String place;
    private LocalDate date;

    public Event(int id, String name, String place, LocalDate date) {
        this.id = id;
        this.name = name;
        this.place = place;
        this.date = date;
    }

    // Getters & setters
    public int getId() { return id; }
    public String getName() { return name; }
    public String getPlace() { return place; }
    public LocalDate getDate() { return date; }

    public void setName(String name) { this.name = name; }
    public void setPlace(String place) { this.place = place; }
    public void setDate(LocalDate date) { this.date = date; }
}
