import java.util.ArrayList;

public class Organizer {
    private String name;
    private String phone;
    private ArrayList<Event> events;

    public Organizer() {
        this.events = new ArrayList<>();
    }

    public Organizer(String name, String phone) {
        this.name = name;
        this.phone = phone;
        this.events = new ArrayList<>();
    }

    //добавить ивент
    public void addEvent(Event event) {
        events.add(event);
    }

    //показать все ивенты организатора
    public void showEvents() {
        System.out.println("Events of " + name + ":");
        for (Event e : events) {
            System.out.println("  " + e);
        }
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public ArrayList<Event> getEvents() { return events; }
    public void setEvents(ArrayList<Event> events) { this.events = events; }

    @Override
    public String toString() {
        return "Organizer{name='" + name + "', phone='" + phone
                + "', events=" + events.size() + "}";
    }
}