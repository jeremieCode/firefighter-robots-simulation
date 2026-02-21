package evenements;


import donnees.robots.Robot;

public class EstNonActif extends Evenement{
    private Robot robot;

    public EstNonActif(long date, Robot robot) {
        super(date);
        this.robot = robot;
    }


    @Override
    public void execute() {
        robot.setEstActif(false);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        EstNonActif other = (EstNonActif) obj;
        return robot.equals(other.robot);
    }

    @Override
    public int hashCode() {
        return robot.hashCode();
    }
}
