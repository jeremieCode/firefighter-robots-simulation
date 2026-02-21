package evenements;


import donnees.robots.Robot;

public class EstActif extends Evenement{
    private Robot robot;

    public EstActif(long date, Robot robot) {
        super(date);
        this.robot = robot;
    }


    @Override
    public void execute() {
        robot.setEstActif(true);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        EstActif other = (EstActif) obj;
        return robot.equals(other.robot);
    }

    @Override
    public int hashCode() {
        return robot.hashCode();
    }
}
