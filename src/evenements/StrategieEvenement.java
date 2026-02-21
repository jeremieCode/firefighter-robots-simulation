package evenements;

import simulation.ChefPompier;
import simulation.Simulateur;

public class StrategieEvenement extends Evenement {

    private final ChefPompier chef;
    private final Simulateur simulateur;

    public StrategieEvenement(long date, ChefPompier chef, Simulateur simulateur) {
        super(date);
        this.chef = chef;
        this.simulateur = simulateur;
    }

    @Override
    public void execute() {
        chef.strategie(simulateur);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        // 2 StrategieEvenement à la même date sont identiques :
        // on évite de doubler l'appel si plusieurs robots finissent en même temps.
        return getDate() == ((StrategieEvenement) obj).getDate();
    }

    @Override
    public int hashCode() {
        return Long.hashCode(getDate());
    }

    @Override
    public String toString() {
        return "StrategieEvenement[date=" + getDate() + "]";
    }
}