package donnees.incendie;

import donnees.carte.Case;
import java.util.Objects;

public class Incendie {

    private Case position;
    private int eauNecessaire;

    public Incendie(Case position, int eauNecessaire) {
        if (position == null) {
            throw new IllegalArgumentException("Position ne peut pas être nulle");
        }
        if (eauNecessaire < 0) {
            throw new IllegalArgumentException("l'Eau necessaire pour éteindre l'incendie doit être positif");
        }
        this.position = position;
        this.eauNecessaire = eauNecessaire;
    }

    public Incendie(Incendie i) {
        this(new Case(i.position), i.eauNecessaire);
    }

    public Case getPosition() {
        return this.position;
    }

    public int getEauNecessaire() {
        return this.eauNecessaire;
    }

    public void versementEau(int eauVerse) {
        if (eauVerse < 0) {
            throw new IllegalArgumentException("L'eau a versé doit être en quantité positive");
        }
        int temp = getEauNecessaire() - eauVerse;
        this.eauNecessaire = temp > 0 ? temp : 0;
    }

    @Override
    public String toString() {
        return "Incendie[position=" + position + ", eauNecessaire=" + eauNecessaire + "]";
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Incendie)) {
            return false;
        }
        Incendie i = (Incendie) other;
        return this.position.equals(i.position);
    }

    @Override
    public int hashCode() {
        return Objects.hash(position);
    }
}
