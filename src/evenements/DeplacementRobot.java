package evenements;

import donnees.carte.*;
import donnees.robots.*;

/**
 * Permet de déplacer un robot sur la carte connaissnt la direction dans laquelle le robot part.
 */
public class DeplacementRobot extends Evenement {

    private Robot robot;
    private Direction direction;

    public DeplacementRobot(Robot robot, long date, Direction direction) {
        super(date);
        this.robot = robot;
        this.direction = direction;
        robot.setDerniereDate(date); 
    }

    @Override
    public void execute() {
        Case destination = robot.getCarte().getVoisin(robot.getPosition(), direction);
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
        DeplacementRobot other = (DeplacementRobot) obj;
        return robot.equals(other.robot) && direction.equals(other.direction);
    }

    @Override
    public int hashCode() {
        return robot.hashCode() + direction.hashCode();
    }

}