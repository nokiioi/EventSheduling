public class Main {
    public static void main(String[] args) {

        Event e1 = new Event("Hackathon", "2027-01-20", "Room С1.1.365", 2);
        Event e2 = new Event("Workshop", "2027-02-05", "Room С1.1.305", 30);

        Participant p1 = new Participant("Aigerim", "aigerim@mail.com", 19);
        Participant p2 = new Participant("Dias", "dias@mail.com", 20);
        Participant p3 = new Participant("Aigerim Copy", "aigerim@mail.com", 19);
        Participant p4 = new Participant("Nurlan", "nurlan@mail.com", 18);

        Organizer org = new Organizer("Madina", "+7 777 123 4567");
        org.addEvent(e1);
        org.addEvent(e2);

        //вывод объектов
        System.out.println(e1);
        System.out.println(e2);
        System.out.println(p1);
        System.out.println(p2);
        System.out.println(org);
        System.out.println();
        org.showEvents();
        System.out.println();

        //регистрация (в хакатон всего 2 места)
        p1.joinEvent(e1);
        p2.joinEvent(e1);
        p4.joinEvent(e1);   // места закончились
        System.out.println("Free places in Hackathon: " + e1.getFreePlaces());
        System.out.println();

        //сравнение объектов
        System.out.println("p1 equals p2? " + p1.equals(p2));
        System.out.println("p1 equals p3 (same email)? " + p1.equals(p3));
        System.out.println("p1 == p3? " + (p1 == p3));

        if (e2.isBiggerThan(e1)) {
            System.out.println(e2.getTitle() + " is bigger than " + e1.getTitle());
        } else {
            System.out.println(e1.getTitle() + " is bigger than " + e2.getTitle());
        }

        //пример сеттера
        e1.setCapacity(10);
        System.out.println("New capacity of Hackathon: " + e1.getCapacity());
    }
}