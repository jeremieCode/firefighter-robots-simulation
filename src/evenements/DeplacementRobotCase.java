package evenements;

import donnees.carte.*;
import donnees.robots.*;

/**
 * Permet de déplacer un robot sur la carte en connaissant directement la case
 * destination.
 */
public class DeplacementRobotCase extends Evenement {
    private Robot robot;
    private Case destination;

    public DeplacementRobotCase(Robot robot, long date, Case destination) {
        super(date);
        this.robot = robot;
        this.destination = destination;

        robot.setDerniereDate(date);
    }

    @Override
    public void execute() {
        Case positionActuelle = robot.getPosition();

        int distLigne = Math.abs(positionActuelle.getLigne() - destination.getLigne());
        int distColonne = Math.abs(positionActuelle.getColonne() - destination.getColonne());
        boolean estAdjacent = (distLigne + distColonne == 1);

        if (!estAdjacent) {
            System.err.println("Avertissement [DeplacementRobotCase] : tentative de déplacement "
                    + "non-adjacent ignorée. Robot en " + positionActuelle
                    + " → destination " + destination);
            return;
        }

        if (robot.peutAller(destination)) {
            robot.setPosition(destination);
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
        DeplacementRobotCase other = (DeplacementRobotCase) obj;
        return robot.equals(other.robot) && destination.equals(other.destination);
    }

    @Override
    public int hashCode() {
        return robot.hashCode() + destination.hashCode();
    }
}
