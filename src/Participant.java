public class Participant {
    private String name;
    private String email;
    private int age;

    public Participant() {
    }

    public Participant(String name, String email, int age) {
        this.name = name;
        this.email = email;
        this.age = age;
    }

    //записаться на ивент
    public void joinEvent(Event event) {
        if (event.register()) {
            System.out.println(name + " registered for " + event.getTitle());
        } else {
            System.out.println(name + " could not register: " + event.getTitle() + " is full");
        }
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    @Override
    public String toString() {
        return "Participant{name='" + name + "', email='" + email + "', age=" + age + "}";
    }

    //2 участника считаются одним человеком, если совпадает email
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Participant)) return false;
        Participant other = (Participant) o;
        return email.equals(other.email);
    }

    @Override
    public int hashCode() {
        return email.hashCode();
    }
}