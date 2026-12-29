import java.util.ArrayList;
import java.util.HashSet;

public class Main {
    public static void main(String[] args) {

        Event e1 = new Event("Open Day", "2027-03-10", "Main Hall", 100);
        Conference c1 = new Conference("Tech Conference", "2027-01-20", "AITU Hall", 200, "Dr. Smith");
        Conference c2 = new Conference("AI Summit", "2027-04-15", "Congress Hall", 500, "Prof. Ivanov");
        Workshop w1 = new Workshop("Java Workshop", "2027-02-05", "Room 305", 25, "Beginner");
        Workshop w2 = new Workshop("Git Workshop", "2027-02-12", "Room 210", 1, "Beginner");

        EventManager manager = new EventManager();
        manager.addEvent(e1);
        manager.addEvent(c1);
        manager.addEvent(c2);
        manager.addEvent(w1);
        manager.addEvent(w2);

        System.out.println("=== POLYMORPHISM: getDescription() ===");
        for (Event e : manager.getAll()) {
            System.out.println(e.getDescription());
        }
        System.out.println();

        Participant p1 = new Participant("Aigerim", "aigerim@mail.com", 19);
        Participant p2 = new Participant("Dias", "dias@mail.com", 20);
        Participant p3 = new Participant("Aigerim Copy", "aigerim@mail.com", 19);
        Organizer org = new Organizer("Madina", "madina@mail.com", "+7 777 123 4567");
        org.addEvent(c1);
        org.addEvent(w1);

        ArrayList<Person> people = new ArrayList<>();
        people.add(p1);
        people.add(p2);
        people.add(org);

        System.out.println("=== PEOPLE (polymorphism: getRole) ===");
        for (Person person : people) {
            System.out.println(person.getRole() + " -> " + person);
        }
        System.out.println();
        org.showEvents();
        System.out.println();

        System.out.println("=== REGISTRATION ===");
        p1.joinEvent(w2);
        p2.joinEvent(w2);   // мест нет, вместимость 1
        System.out.println();

        EventManager.printList("FILTER: capacity >= 100", manager.filterByMinCapacity(100));
        EventManager.printList("FILTER: location = Room 305", manager.filterByLocation("Room 305"));
        System.out.println();

        EventManager.printList("SEARCH: title contains 'workshop'", manager.searchByTitle("workshop"));
        EventManager.printList("SEARCH: title contains 'xyz'", manager.searchByTitle("xyz"));
        System.out.println();

        EventManager.printList("SORT by capacity", manager.sortByCapacity());
        EventManager.printList("SORT by title", manager.sortByTitle());
        EventManager.printList("SORT by date", manager.sortByDate());
        System.out.println();

        System.out.println("=== EQUALS / HASHCODE ===");
        System.out.println("p1 equals p2? " + p1.equals(p2));
        System.out.println("p1 equals p3 (same email and age)? " + p1.equals(p3));
        System.out.println("p1 == p3? " + (p1 == p3));
        System.out.println("p1 hashCode == p3 hashCode? " + (p1.hashCode() == p3.hashCode()));

        HashSet<Participant> set = new HashSet<>();
        set.add(p1);
        set.add(p2);
        set.add(p3);
        System.out.println("HashSet size (expected 2): " + set.size());

        Conference c1copy = new Conference("Tech Conference", "2027-01-20", "AITU Hall", 200, "Dr. Smith");
        System.out.println("c1 equals c1copy? " + c1.equals(c1copy));
        System.out.println("c1 equals w1? " + c1.equals(w1));

        try {
            e1.setCapacity(-5);
        } catch (IllegalArgumentException ex) {
            System.out.println("Error caught: " + ex.getMessage());
        }
    }
}