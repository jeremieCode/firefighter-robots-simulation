package evenements;

import donnees.incendie.*;
import donnees.robots.*;
import simulation.*;

public class Extinction extends Evenement {
    
    private Robot robot;
    private Incendie incendie;
    private DonneesSimulation donneesSimulation;

    public Extinction(long date, Robot robot, Incendie incendie, DonneesSimulation donneesSimulation) {
        super(date);
        this.robot = robot;
        this.incendie = incendie;
        this.donneesSimulation = donneesSimulation;
        robot.setDerniereDate(date);
    }

    @Override
    public void execute() {
        if (robot.getPosition().equals(incendie.getPosition())) {
            int eauNecessaire = incendie.getEauNecessaire();
            int eauVerse = Math.min(robot.getQuantiteEau(), eauNecessaire);
            incendie.versementEau(eauVerse);
            robot.deverserEau(eauVerse);
            if (incendie.getEauNecessaire() == 0) {
                donneesSimulation.retirerIncendie(incendie);
            }
        }
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Extinction other = (Extinction) obj;
        return robot.equals(other.robot) && incendie.equals(other.incendie);
    }

    @Override
    public int hashCode() {
        return robot.hashCode() + incendie.hashCode();
    }
}