package simulation;

import gui.GUISimulator;
import gui.ImageElement;
import gui.Simulable;

import donnees.carte.*;
import donnees.robots.*;
import donnees.incendie.*;
import evenements.*;
import io.LecteurDonnees;

import java.util.PriorityQueue;
import java.io.FileNotFoundException;
import java.util.zip.DataFormatException;

public class Simulateur implements Simulable {

    private GUISimulator gui;
    private DonneesSimulation donnees;
    private long dateSimulation;
    private String fichierDonnees;
    private PriorityQueue<Evenement> evenements;

    private int tailleCase;
    private int decalageX;
    private int decalageY;

    private ChefPompier chef;

    public Simulateur(GUISimulator gui, String fichierDonnees) {
        this.gui = gui;
        this.fichierDonnees = fichierDonnees;
        this.dateSimulation = 0L;
        this.evenements = new PriorityQueue<>();
        chargerDonnees();
        this.chef = new ChefPompier(this.getDonnees());
        gui.setSimulable(this);
        calculerDimensions();
        planifierStrategie(0L);
        dessine();
    }

    public void planifierStrategie(long date) {
        ajouterEvenement(new StrategieEvenement(date, chef, this));
    }

    private void calculerDimensions() {
        Carte carte = donnees.getCarte();
        int hauteur = gui.getPanelHeight() / carte.getNbLignes();
        int largeur = gui.getPanelWidth() / carte.getNbColonnes();
        this.tailleCase = Math.min(hauteur, largeur);
        this.decalageY = (largeur < hauteur)
                ? (gui.getPanelHeight() - carte.getNbLignes() * tailleCase) / 2
                : 0;
        this.decalageX = (largeur < hauteur)
                ? 0
                : (gui.getPanelWidth() - carte.getNbColonnes() * tailleCase) / 2;
    }

    private void chargerDonnees() {
        try {
            this.donnees = LecteurDonnees.creeDonnees(fichierDonnees);
        } catch (FileNotFoundException e) {
            System.err.println("Erreur : fichier " + fichierDonnees + " non trouvé");
            e.printStackTrace();
            System.exit(1);
        } catch (DataFormatException e) {
            System.err.println("Erreur dans le format des données");
            e.printStackTrace();
            System.exit(1);
        }
    }

    public DonneesSimulation getDonnees() {
        return this.donnees;
    }

    public long getDateSimulation() {
        return this.dateSimulation;
    }

    private void dessine() {
        gui.reset();
        dessineCarte();
        dessineIncendies();
        dessineRobots();
        gui.repaint();
    }

    private void dessineCarte() {
        Carte carte = donnees.getCarte();
        for (int i = 0; i < carte.getNbLignes(); i++) {
            for (int j = 0; j < carte.getNbColonnes(); j++) {
                dessineCase(j * tailleCase + decalageX, i * tailleCase + decalageY,
                        carte.getCase(i, j), tailleCase);
            }
        }
    }

    private void dessineCase(int x, int y, Case caseSrc, int tailleCase) {
        gui.addGraphicalElement(new ImageElement(x, y,
                "assets/decors/" + caseSrc.getNature().getImagePath(),
                tailleCase, tailleCase, null));
    }

    private void dessineIncendies() {
        for (Incendie incendie : donnees.getIncendies()) {
            if (incendie.getEauNecessaire() > 0) {
                int y = incendie.getPosition().getLigne() * tailleCase + decalageY + tailleCase / 4;
                int x = incendie.getPosition().getColonne() * tailleCase + decalageX + tailleCase / 4;
                gui.addGraphicalElement(new ImageElement(x, y, "assets/feu.png",
                        tailleCase / 2, tailleCase / 2, null));
            }
        }
    }

    private void dessineRobots() {
        for (Robot robot : donnees.getRobots()) {
            int y = robot.getPosition().getLigne() * tailleCase + decalageY + tailleCase / 4;
            int x = robot.getPosition().getColonne() * tailleCase + decalageX + tailleCase / 4;
            gui.addGraphicalElement(new ImageElement(x, y,
                    "assets/robots/" + robot.getImagePath(),
                    tailleCase / 2, tailleCase / 2, null));
        }
    }

    public void ajouterEvenement(Evenement e) {
        this.evenements.add(e);
    }

    private void incrementeDate() {
        if (!evenements.isEmpty()) {
            this.dateSimulation = evenements.peek().getDate();
        } else {
            this.dateSimulation++;
        }
    }

    public boolean simulationTerminee() {
        return evenements.isEmpty();
    }

    public void next() {
        incrementeDate();
        while (!simulationTerminee() && evenements.peek().getDate() <= dateSimulation) {
            Evenement e = evenements.poll();
            e.execute();
        }
        dessine();
    }

    @Override
    public void restart() {
        this.dateSimulation = 0L;
        this.evenements = new PriorityQueue<>();
        chargerDonnees();
        this.chef = new ChefPompier(this.getDonnees());
        gui.setSimulable(this);
        calculerDimensions();
        planifierStrategie(0L);
        dessine();
    }

    public void scenario0() {
        Robot robot = donnees.getRobots().get(0);
        robot.deplacer(Direction.NORD, 1, this);
        robot.deplacer(Direction.NORD, this);
        robot.deplacer(Direction.NORD, this);
        robot.deplacer(Direction.NORD, this);
        robot.deplacer(Direction.NORD, this);
    }

    public void scenario0Bis() {
        Robot robot = donnees.getRobots().get(0);
        for (int i = 1; i <= 4; i++) {
            ajouterEvenement(new DeplacementRobot(robot, i, Direction.NORD));
        }
    }

    public void scenario1() {
        Robot robot = donnees.getRobots().get(1);
        robot.deplacer(Direction.NORD, this);
        Incendie incendie = donnees.getIncendies().stream()
                .filter(i -> i.getPosition().equals(donnees.getCarte().getCase(5, 5)))
                .findFirst()
                .orElse(null);
        robot.verser(incendie, this);
        robot.deplacer(Direction.OUEST, this);
        robot.deplacer(Direction.OUEST, this);
        robot.remplir(this);
        robot.deplacer(Direction.EST, this);
        robot.deplacer(Direction.EST, this);
        robot.verser(incendie, this);
    }

    public void scenario1Bis() {
        Robot robot = donnees.getRobots().get(1);
        ajouterEvenement(new DeplacementRobot(robot, 1, Direction.NORD));

        Incendie incendie = donnees.getIncendies().stream()
                .filter(i -> i.getPosition().equals(donnees.getCarte().getCase(5, 5)))
                .findFirst()
                .orElse(null);
        ajouterEvenement(new Extinction(2, robot, incendie, this.getDonnees()));
        ajouterEvenement(new DeplacementRobot(robot, 3, Direction.OUEST));
        ajouterEvenement(new DeplacementRobot(robot, 4, Direction.OUEST));
        ajouterEvenement(new Remplissage(5, robot));
        ajouterEvenement(new DeplacementRobot(robot, 6, Direction.EST));
        ajouterEvenement(new DeplacementRobot(robot, 7, Direction.EST));

        incendie = donnees.getIncendies().stream()
                .filter(i -> i.getPosition().equals(donnees.getCarte().getCase(5, 5)))
                .findFirst()
                .orElse(null);
        ajouterEvenement(new Extinction(8, robot, incendie, this.getDonnees()));
    }

    public void testDijkstra() {
        Robot robot = donnees.getRobots().get(2);
        Case arrivee = donnees.getCarte().getCase(4, 1);
        robot.parcourir(this, arrivee, this.dateSimulation);
    }
}
