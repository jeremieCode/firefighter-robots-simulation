package simulation;

import donnees.incendie.*;
import donnees.robots.*;
import donnees.carte.*;
import java.util.ArrayList;
import java.util.List;

public class ChefPompier {
    List<Robot> robots;
    List<Incendie> incendies;
    Carte carte;

    public ChefPompier(DonneesSimulation donnees) {
        this.robots = donnees.getRobots();
        this.incendies = donnees.getIncendies();
        this.carte = donnees.getCarte();
    }

    private void traiterRobotsPourEau(Simulateur simulateur) {
        for (Robot robot : robots) {
            if (robot.getQuantiteEau() == 0 && !robot.estActif()) {
                Case caseEau = trouverCaseEauLaPlusProche(robot);
                if (caseEau != null) {
                    robot.setEstActif(true);
                    try {
                        robot.parcourirPourEau(simulateur, caseEau);
                        robot.remplir(simulateur);
                        robot.seRendreInactif(simulateur);
                    } catch (RuntimeException e) {
                        System.err.println("Impossible de trouver un chemin vers l'eau pour : " + robot);
                        robot.setEstActif(false);
                    }
                }
            }
        }
    }

    public void strategie(Simulateur simulateur) {
        traiterRobotsPourEau(simulateur);
        traiterIncendies(simulateur);
    }

    private Case trouverCaseEauLaPlusProche(Robot robot) {
        Case posRobot = robot.getPosition();
        Case caseEauLaPlusProche = null;
        int distanceMin = Integer.MAX_VALUE;

        for (int i = 0; i < carte.getNbLignes(); i++) {
            for (int j = 0; j < carte.getNbColonnes(); j++) {
                Case c = carte.getCase(i, j);
                if (c.getNature() == NatureTerrain.EAU) {
                    int distance = Math.abs(c.getLigne() - posRobot.getLigne())
                            + Math.abs(c.getColonne() - posRobot.getColonne());
                    if (distance < distanceMin) {
                        distanceMin = distance;
                        caseEauLaPlusProche = c;
                    }
                }
            }
        }
        return caseEauLaPlusProche;
    }

    private void traiterIncendies(Simulateur simulateur) {
        List<Incendie> incendiesEteints = new ArrayList<>();

        for (Incendie incendie : incendies) {
            if (incendie.getEauNecessaire() == 0) {
                incendiesEteints.add(incendie);
            } else {
                for (Robot robot : robots) {
                    if (!robot.estActif() && robot.peutAller(incendie.getPosition()) && robot.getQuantiteEau() != 0) {
                        robot.setEstActif(true);
                        try {
                            robot.parcourir(simulateur, incendie.getPosition());
                            robot.verser(incendie, simulateur);
                            robot.seRendreInactif(simulateur);
                        } catch (RuntimeException e) {
                            System.err.println("Impossible de trouver un chemin vers l'incendie pour : " + robot);
                            robot.setEstActif(false);
                        }
                        break;
                    }
                }
            }
        }
        incendies.removeAll(incendiesEteints);
    }

    @Override

    public String toString() {
        return "ChefPompier[robots=" + robots
                + ", incendies=" + incendies
                + ", carte=" + carte + ']';
    }
}
