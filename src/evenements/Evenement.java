package evenements;

import java.util.Objects;


public abstract class Evenement implements Comparable<Evenement> {
    private long date;

    public Evenement(long date) {
        this.date = date;
    }

    public long getDate() {
        return date;
    }

    public abstract void execute();

    @Override
    public int compareTo(Evenement other) {
        return Long.compare(this.date, other.date);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || getClass() != other.getClass()) {
            return false;
        }
        Evenement e = (Evenement) other;
        return this.date == e.date;
    }

    @Override
    public int hashCode() {
        return Objects.hash(getClass(), date);
    }
}
