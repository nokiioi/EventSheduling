import java.util.Objects;

public class Participant extends Person {
    private int age;

    public Participant() {
        super();
    }

    public Participant(String name, String email, int age) {
        super(name, email);
        this.age = age;
    }

    @Override
    public String getRole() {
        return "Participant";
    }

    public void joinEvent(Event event) {
        if (event.register()) {
            System.out.println(getName() + " registered for " + event.getTitle());
        } else {
            System.out.println(getName() + " could not register: " + event.getTitle() + " is full");
        }
    }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    @Override
    public String toString() {
        return "Participant{name='" + getName() + "', email='" + getEmail() + "', age=" + age + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        Participant other = (Participant) o;
        return age == other.age;
    }

    @Override
    public int hashCode() {
        return Objects.hash(getEmail(), age);
    }
}