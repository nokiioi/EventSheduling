import java.util.Objects;

public class Event {
    private String title;
    private String date;
    private String location;
    private int capacity;
    private int registered;

    public Event() {
    }

    public Event(String title, String date, String location, int capacity) {
        this.title = title;
        this.date = date;
        this.location = location;
        setCapacity(capacity);
        this.registered = 0;
    }

    public boolean register() {
        if (registered < capacity) {
            registered++;
            return true;
        }
        return false;
    }

    public int getFreePlaces() {
        return capacity - registered;
    }

    public boolean isBiggerThan(Event other) {
        return this.capacity > other.capacity;
    }

    public String getDescription() {
        return "Event '" + title + "' on " + date + " at " + location;
    }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public int getCapacity() { return capacity; }

    public void setCapacity(int capacity) {
        if (capacity < 0) {
            throw new IllegalArgumentException("Capacity cannot be negative");
        }
        this.capacity = capacity;
    }

    public int getRegistered() { return registered; }
    public void setRegistered(int registered) { this.registered = registered; }

    @Override
    public String toString() {
        return "Event{title='" + title + "', date='" + date + "', location='" + location
                + "', capacity=" + capacity + ", registered=" + registered + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Event other = (Event) o;
        return Objects.equals(title, other.title)
                && Objects.equals(date, other.date)
                && Objects.equals(location, other.location);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, date, location);
    }
}