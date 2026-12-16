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
        this.capacity = capacity;
        this.registered = 0;
    }

    //запись участника, true если место есть
    public boolean register() {
        if (registered < capacity) {
            registered++;
            return true;
        }
        return false;
    }

    //сколько свободных мест
    public int getFreePlaces() {
        return capacity - registered;
    }

    //сравнение у какого ивента вместимость больше
    public boolean isBiggerThan(Event other) {
        return this.capacity > other.capacity;
    }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) { this.capacity = capacity; }

    public int getRegistered() { return registered; }
    public void setRegistered(int registered) { this.registered = registered; }

    @Override
    public String toString() {
        return "Event{title='" + title + "', date='" + date + "', location='" + location
                + "', capacity=" + capacity + ", registered=" + registered + "}";
    }
}