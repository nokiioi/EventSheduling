import java.util.ArrayList;
import java.util.Objects;

public class Organizer extends Person {
    private String phone;
    private ArrayList<Event> events;

    public Organizer() {
        super();
        this.events = new ArrayList<>();
    }

    public Organizer(String name, String email, String phone) {
        super(name, email);
        this.phone = phone;
        this.events = new ArrayList<>();
    }

    @Override
    public String getRole() {
        return "Organizer";
    }

    public void addEvent(Event event) {
        events.add(event);
    }

    public void showEvents() {
        System.out.println("Events of " + getName() + ":");
        for (Event e : events) {
            System.out.println("  " + e.getDescription());
        }
    }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public ArrayList<Event> getEvents() { return events; }
    public void setEvents(ArrayList<Event> events) { this.events = events; }

    @Override
    public String toString() {
        return "Organizer{name='" + getName() + "', email='" + getEmail()
                + "', phone='" + phone + "', events=" + events.size() + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        Organizer other = (Organizer) o;
        return Objects.equals(phone, other.phone);
    }

    @Override
    public int hashCode() {
        return Objects.hash(getEmail(), phone);
    }
}