package parcours;

import java.util.Comparator;
import java.util.PriorityQueue;

import donnees.carte.*;
import donnees.robots.*;

public class PlusCourtChemin {
    
    public static long tempsDeplacement(Robot robot, Case depart, Case arrive) {
        int tailleCase = robot.getCarte().getTailleCases();
        double vitesseDepart = robot.getVitesse(depart.getNature());
        double vitesseArrive = robot.getVitesse(arrive.getNature());
        double vitesseMoyenne = (vitesseDepart + vitesseArrive) / 2;
        return robot.peutSeDeplacer(depart.getNature()) && robot.peutSeDeplacer(arrive.getNature()) ? Math.round((tailleCase / vitesseMoyenne)) : Long.MAX_VALUE;
    }

    public static Chemin dijkstra(Robot robot, Case depart, Case arrive, long date) {     
        int nbLignes = robot.getCarte().getNbLignes();
        int nbColonnes = robot.getCarte().getNbColonnes();
        long[][] distances = new long[nbLignes][nbColonnes];
        Chemin[][] chemins  = new Chemin[nbLignes][nbColonnes];
        for (int i = 0; i < nbLignes; i++) {
            for (int j = 0; j < nbColonnes; j++) {
                distances[i][j] = Long.MAX_VALUE;
                chemins[i][j] = new Chemin();
            }
        }
        distances[depart.getLigne()][depart.getColonne()] = date;
        chemins[depart.getLigne()][depart.getColonne()].addElement(depart, date);
        PriorityQueue<Case> queue = new PriorityQueue<>(Comparator.comparing(elem -> distances[elem.getLigne()][elem.getColonne()]));
        queue.add(depart);
        while (!queue.isEmpty()) {
            Case current = queue.poll();
            if (current.equals(arrive)) {
                return chemins[current.getLigne()][current.getColonne()];
            }

            if (!robot.peutSeDeplacer(current.getNature())) {
                continue;
            }

            for (Direction dir : Direction.values()) {
                if (!robot.getCarte().voisinExiste(current, dir)) {
                    continue;
                }
                if (!robot.peutSeDeplacer(robot.getCarte().getVoisin(current, dir).getNature())) {
                    continue;
                }
                Case voisin = robot.getCarte().getVoisin(current, dir);
                long newDistance = distances[current.getLigne()][current.getColonne()] + tempsDeplacement(robot, current, voisin);

                if (newDistance < distances[voisin.getLigne()][voisin.getColonne()]) {
                    distances[voisin.getLigne()][voisin.getColonne()] = newDistance;
                    chemins[voisin.getLigne()][voisin.getColonne()] = chemins[current.getLigne()][current.getColonne()].copieChemin(); 
                    chemins[voisin.getLigne()][voisin.getColonne()].addElement(voisin, newDistance);
                    queue.add(voisin);
                }
            }
            
        }
        throw new RuntimeException("Aucun chemin trouvé entre les cases de départ et d'arrivée.");
    }

    public static Chemin dijkstraPourEau(Robot robot, Case depart, Case arrive, long date) {

        if (arrive == null) {
            throw new IllegalArgumentException("La destination ne peut pas être nulle.");
        }
        if (arrive.getNature() != NatureTerrain.EAU) {
            throw new IllegalArgumentException("Ca doit être de l'eau");
        }
        int nbLignes = robot.getCarte().getNbLignes();
        int nbColonnes = robot.getCarte().getNbColonnes();
        long[][] distances = new long[nbLignes][nbColonnes];
        Chemin[][] chemins  = new Chemin[nbLignes][nbColonnes];
        for (int i = 0; i < nbLignes; i++) {
            for (int j = 0; j < nbColonnes; j++) {
                distances[i][j] = Long.MAX_VALUE;
                chemins[i][j] = new Chemin();
            }
        }
        distances[depart.getLigne()][depart.getColonne()] = date;
        chemins[depart.getLigne()][depart.getColonne()].addElement(depart, date);
        PriorityQueue<Case> queue = new PriorityQueue<>(Comparator.comparing(elem -> distances[elem.getLigne()][elem.getColonne()]));
        queue.add(depart);
        while (!queue.isEmpty()) {
            Case current = queue.poll();
            if (current.equals(arrive)) {
                return chemins[current.getLigne()][current.getColonne()];
            }
            if (!robot.peutSeDeplacer(current.getNature())) {
                continue;
            }
            for (Direction dir : Direction.values()) {
                if (!robot.getCarte().voisinExiste(current, dir)) {
                    continue;
                }
                Case voisin = robot.getCarte().getVoisin(current, dir);
                if (voisin.getNature() != NatureTerrain.EAU && !robot.peutSeDeplacer(voisin.getNature())) {
                    continue;
                }
                long newDistance = distances[current.getLigne()][current.getColonne()] + tempsDeplacement(robot, current, voisin);
                if (newDistance < distances[voisin.getLigne()][voisin.getColonne()]) {
                    distances[voisin.getLigne()][voisin.getColonne()] = newDistance;
                    chemins[voisin.getLigne()][voisin.getColonne()] = chemins[current.getLigne()][current.getColonne()].copieChemin(); 
                    chemins[voisin.getLigne()][voisin.getColonne()].addElement(voisin, newDistance);
                    queue.add(voisin);
                }
            }
        }
        throw new RuntimeException("Aucun chemin vers l'eau trouvé depuis la position du robot.");
    }
}
