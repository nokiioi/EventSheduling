import java.util.Objects;

public class Conference extends Event {
    private String speaker;

    public Conference() {
        super();
    }

    public Conference(String title, String date, String location, int capacity, String speaker) {
        super(title, date, location, capacity);
        this.speaker = speaker;
    }

    public String getSpeaker() { return speaker; }
    public void setSpeaker(String speaker) { this.speaker = speaker; }

    @Override
    public String getDescription() {
        return "Conference '" + getTitle() + "' on " + getDate() + " at " + getLocation()
                + ", main speaker: " + speaker;
    }

    @Override
    public String toString() {
        return "Conference{" + super.toString() + ", speaker='" + speaker + "'}";
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        Conference other = (Conference) o;
        return Objects.equals(speaker, other.speaker);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), speaker);
    }
}