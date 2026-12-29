import java.util.ArrayList;
import java.util.Comparator;

public class EventManager {
    private ArrayList<Event> events;

    public EventManager() {
        this.events = new ArrayList<>();
    }

    public void addEvent(Event event) {
        events.add(event);
    }

    public void removeEvent(Event event) {
        events.remove(event);
    }

    public ArrayList<Event> getAll() {
        return new ArrayList<>(events);
    }

    public int size() {
        return events.size();
    }

    public ArrayList<Event> filterByMinCapacity(int minCapacity) {
        ArrayList<Event> result = new ArrayList<>();
        for (Event e : events) {
            if (e.getCapacity() >= minCapacity) {
                result.add(e);
            }
        }
        return result;
    }

    public ArrayList<Event> filterByLocation(String location) {
        ArrayList<Event> result = new ArrayList<>();
        for (Event e : events) {
            if (e.getLocation().equalsIgnoreCase(location)) {
                result.add(e);
            }
        }
        return result;
    }

    public ArrayList<Event> searchByTitle(String keyword) {
        ArrayList<Event> result = new ArrayList<>();
        for (Event e : events) {
            if (e.getTitle().toLowerCase().contains(keyword.toLowerCase())) {
                result.add(e);
            }
        }
        return result;
    }

    public ArrayList<Event> sortByCapacity() {
        ArrayList<Event> sorted = new ArrayList<>(events);
        sorted.sort(Comparator.comparingInt(Event::getCapacity));
        return sorted;
    }

    public ArrayList<Event> sortByTitle() {
        ArrayList<Event> sorted = new ArrayList<>(events);
        sorted.sort(Comparator.comparing(Event::getTitle));
        return sorted;
    }

    public ArrayList<Event> sortByDate() {
        ArrayList<Event> sorted = new ArrayList<>(events);
        sorted.sort(Comparator.comparing(Event::getDate));
        return sorted;
    }

    public static void printList(String header, ArrayList<Event> list) {
        System.out.println("--- " + header + " ---");
        if (list.isEmpty()) {
            System.out.println("  (nothing found)");
        }
        for (Event e : list) {
            System.out.println("  " + e.getTitle() + " | " + e.getDate()
                    + " | " + e.getLocation() + " | capacity " + e.getCapacity());
        }
    }
}