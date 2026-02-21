package evenements;

import donnees.robots.*;

public class Remplissage extends Evenement {
    private Robot robot;

    public Remplissage(long date, Robot robot) {
        super(date);
        this.robot = robot;
        robot.setDerniereDate(date);
    }

    @Override
    public void execute() {
        if(robot.peutRemplir(this.robot.getPosition())) {
            robot.remplirReservoir();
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
        Remplissage other = (Remplissage) obj;
        return robot.equals(other.robot);
    }

    @Override
    public int hashCode() {
        return robot.hashCode();
    }
}