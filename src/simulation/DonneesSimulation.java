package simulation;

import donnees.carte.*;
import donnees.robots.*;
import donnees.incendie.*;

import java.util.List;


public class DonneesSimulation {
    
    private Carte carte;
    private List<Incendie> incendies;
    private List<Robot> robots;

    public DonneesSimulation(Carte carte, List<Robot> robots, List<Incendie> incendies) {
        this.carte = carte;
        this.robots = robots;
        this.incendies = incendies;
    }

    public Carte getCarte() {
        return this.carte;
    }
    
    public List<Incendie> getIncendies() {
        return this.incendies;
    }

    public List<Robot> getRobots() {
        return this.robots;
    }

    public void setCarte(Carte carte) {
        this.carte = carte;
    }

    public void setIncendies(List<Incendie> incendies) {
        this.incendies = incendies;
    }

    public void setRobots(List<Robot> robots) {
        this.robots = robots;
    }

    public void retirerIncendie(Incendie incendie) {
        this.incendies.remove(incendie);
    }

    public void ajouterIncendie(Incendie incendie) {
        this.incendies.add(incendie);
    }

    public void ajouterRobot(Robot robot) {
        this.robots.add(robot);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("DonneesSimulation:\n");
        sb.append("====================\n\n");
        
        sb.append("CARTE:\n");
        sb.append("------\n");
        sb.append("Dimensions: ").append(carte.getNbLignes()).append("x").append(carte.getNbColonnes()).append("\n");
        sb.append("Taille des cases: ").append(carte.getTailleCases()).append("\n\n");
        
        sb.append("INCENDIES (").append(incendies.size()).append("):\n");
        sb.append("--------------\n");
        for (int i = 0; i < incendies.size(); i++) {
            sb.append("Incendie ").append(i).append(": ").append(incendies.get(i)).append("\n");
        }
        sb.append("\n");
        
        sb.append("ROBOTS (").append(robots.size()).append("):\n");
        sb.append("-----------\n");
        for (int i = 0; i < robots.size(); i++) {
            sb.append("Robot ").append(i).append(": ").append(robots.get(i)).append("\n");
        }
        
        return sb.toString();
    }

}