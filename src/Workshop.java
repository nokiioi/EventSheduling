import java.util.Objects;

public class Workshop extends Event {
    private String level;

    public Workshop() {
        super();
    }

    public Workshop(String title, String date, String location, int capacity, String level) {
        super(title, date, location, capacity);
        this.level = level;
    }

    public String getLevel() { return level; }
    public void setLevel(String level) { this.level = level; }

    @Override
    public String getDescription() {
        return "Workshop '" + getTitle() + "' on " + getDate() + " at " + getLocation()
                + ", level: " + level;
    }

    @Override
    public String toString() {
        return "Workshop{" + super.toString() + ", level='" + level + "'}";
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        Workshop other = (Workshop) o;
        return Objects.equals(level, other.level);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), level);
    }
}