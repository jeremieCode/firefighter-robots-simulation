package donnees.robots;

import donnees.carte.*;
import donnees.incendie.Incendie;
import evenements.*;
import simulation.*;
import parcours.*;

public abstract class Robot {

    private Case position;
    private final Carte carte;
    private final int capaciteReservoir;
    private int quantiteEau;
    private double vitesse;
    private final int tempsRemplissage;
    private final int tempsVersment;
    private final int quantiteVersment;
    private long derniereDate;
    private boolean estActif;

    protected Robot(Case position, Carte carte, int capaciteReservoir, double vitesse,
            int tempsRemplissage, int tempsVersment, int quantiteVersment) {

        validateConstructorParams(position, carte, capaciteReservoir, vitesse);

        this.position = position;
        this.carte = carte;
        this.capaciteReservoir = capaciteReservoir;
        this.quantiteEau = capaciteReservoir;
        this.vitesse = vitesse / 3.6;
        this.tempsRemplissage = tempsRemplissage;
        this.tempsVersment = tempsVersment;
        this.quantiteVersment = quantiteVersment;
        this.derniereDate = 0;
        this.estActif = false;
    }

    private void validateConstructorParams(Case position, Carte carte,
                                           int capaciteReservoir, double vitesse) {
        if (position == null) {
            throw new IllegalArgumentException("La position ne peut pas être nulle.");
        }
        if (carte == null) {
            throw new IllegalArgumentException("La carte ne peut pas être nulle.");
        }
        if (capaciteReservoir < 0) {
            throw new IllegalArgumentException("La capacité du réservoir doit être positive.");
        }
        if (vitesse < 0) {
            throw new IllegalArgumentException("La vitesse doit être positive.");
        }
    }

    public Case getPosition() {
        return this.position;
    }

    public Carte getCarte() {
        return this.carte;
    }

    public int getQuantiteEau() {
        return this.quantiteEau;
    }

    public int getCapaciteReservoir() {
        return this.capaciteReservoir;
    }

    /** retourne la vitesse en m/s (stockée après conversion depuis km/h). */
    public double getVitesse() {
        return this.vitesse;
    }

    public int getTempsRemplissage() {
        return this.tempsRemplissage;
    }

    public int getTempsVersment() {
        return this.tempsVersment;
    }

    public int getQuantiteVersment() {
        return this.quantiteVersment;
    }

    public long getDerniereDate() {
        return this.derniereDate;
    }

    public boolean estActif() {
        return this.estActif;
    }

    public void setPosition(Case destination) {
        if (destination == null) {
            throw new IllegalArgumentException("La destination ne peut pas être nulle.");
        }
        if (!peutSeDeplacer(destination.getNature())) {
            throw new IllegalArgumentException("Le robot ne peut pas se déplacer sur ce type de terrain.");
        }
        this.position = destination;
    }

    public void setDerniereDate(long date) {
        this.derniereDate = date;
    }

    public void setEstActif(boolean valeur) {
        this.estActif = valeur;
    }

    public void seRendreInactif(Simulateur simulateur) {
        long date = this.getDerniereDate();
        simulateur.ajouterEvenement(new EstNonActif(date, this));
        simulateur.planifierStrategie(date);
    }

    public void deverserEau(int volume) {
        if (volume < 0) {
            throw new IllegalArgumentException("Le volume d'eau déversé doit être positif");
        }
        if (volume > this.quantiteEau) {
            throw new IllegalArgumentException("Le volume d'eau dans le réservoir est insuffisant");
        }
        this.quantiteEau -= volume;
    }

    public void remplirReservoir() {
        if (!peutRemplir(this.position)) {
            throw new IllegalStateException("Le robot ne peut pas se remplir à cette position");
        }
        this.quantiteEau = this.capaciteReservoir;
    }

    public boolean peutAller(Case destination) {
        if (destination == null) {
            return false;
        }
        NatureTerrain nature = destination.getNature();
        if (!peutSeDeplacer(nature)) {
            return false;
        }
        int lig = destination.getLigne();
        int col = destination.getColonne();
        return !(lig < 0 || lig >= carte.getNbLignes() ||
                 col < 0 || col >= carte.getNbColonnes());
    }

    public double calculerDureeTraverserCases(Case caseSrc, Case caseDest) {
        double vitesseSrc  = getVitesse(caseSrc.getNature());
        double vitesseDest = getVitesse(caseDest.getNature());
        double vitesseMoyenne = (vitesseSrc + vitesseDest) / 2.0;
        return (double) carte.getTailleCases() / vitesseMoyenne;
    }

    public void deplacer(Direction direction, Simulateur simulateur) {
        Case destination = carte.getVoisin(position, direction);
        if (peutAller(destination)) {
            long duree = (long) calculerDureeTraverserCases(position, destination);
            long date = this.getDerniereDate() + duree;
            simulateur.ajouterEvenement(new DeplacementRobot(this, date, direction));
        }
    }

    public void deplacer(Direction direction, long date, Simulateur simulateur) {
        Case destination = carte.getVoisin(position, direction);
        if (peutAller(destination)) {
            simulateur.ajouterEvenement(new DeplacementRobot(this, date, direction));
        }
    }

    public void parcourir(Simulateur simulateur, Case destination, long date) {
        if (destination == null) {
            throw new IllegalArgumentException("La destination ne peut pas être nulle.");
        }
        if (!peutAller(destination)) {
            throw new IllegalArgumentException("Le robot ne peut pas se déplacer sur ce type de terrain.");
        }
        Chemin chemin = PlusCourtChemin.dijkstra(this, this.position, destination, date);
        int index = 0;
        for (CaseTemps caseCourante : chemin.getCheminCases()) {
            if (index++ == 0) continue; // on saute la case de départ
            simulateur.ajouterEvenement(
                    new DeplacementRobotCase(this, caseCourante.getTemps(),
                                             caseCourante.getCaseCourante()));
        }
    }

    public void parcourir(Simulateur simulateur, Case destination) {
        if (destination == null) {
            throw new IllegalArgumentException("La destination ne peut pas être nulle.");
        }
        if (!peutAller(destination)) {
            throw new IllegalArgumentException("Le robot ne peut pas se déplacer sur ce type de terrain.");
        }
        Chemin chemin = PlusCourtChemin.dijkstra(this, this.position, destination, this.derniereDate);
        int index = 0;
        for (CaseTemps caseCourante : chemin.getCheminCases()) {
            if (index++ == 0) continue;
            simulateur.ajouterEvenement(
                    new DeplacementRobotCase(this, caseCourante.getTemps(),
                                             caseCourante.getCaseCourante()));
        }
    }

    public void parcourirPourEau(Simulateur simulateur, Case destination) {
        if (destination == null) {
            throw new IllegalArgumentException("La destination ne peut pas être nulle.");
        }
        if (destination.getNature() != NatureTerrain.EAU) {
            throw new IllegalArgumentException("La destination doit être une case d'eau.");
        }
        Chemin chemin = PlusCourtChemin.dijkstraPourEau(
                this, this.position, destination, this.derniereDate);

        int index = 0;
        int taille = chemin.getCheminCases().size();
        for (CaseTemps caseCourante : chemin.getCheminCases()) {
            if (index == 0) {
                index++;
                continue; // sauter la case de départ
            }
            if (!doitSePositionnerSurEau() && index == taille - 1) {
                index++;
                continue;
            }
            simulateur.ajouterEvenement(
                    new DeplacementRobotCase(this, caseCourante.getTemps(),
                                             caseCourante.getCaseCourante()));
            index++;
        }
    }

    public void verser(Incendie incendie, Simulateur simulateur) {
        if (incendie == null) {
            throw new IllegalArgumentException("L'incendie ne peut pas être nul.");
        }
        if (incendie.getEauNecessaire() == 0) {
            return;
        }
        long date = (long) Math.ceil(this.getDerniereDate()
                + Math.min(incendie.getEauNecessaire(), this.quantiteEau)
                * ((double) tempsVersment / quantiteVersment));
        simulateur.ajouterEvenement(new Extinction(date, this, incendie, simulateur.getDonnees()));
    }

    public void verser(Incendie incendie, long date, Simulateur simulateur) {
        if (incendie == null) {
            throw new IllegalArgumentException("L'incendie ne peut pas être nul.");
        }
        if (incendie.getEauNecessaire() == 0) {
            return;
        }
        simulateur.ajouterEvenement(new Extinction(date, this, incendie, simulateur.getDonnees()));
    }

    public void remplir(Simulateur simulateur) {
        long dateRemplissage = this.getDerniereDate() + tempsRemplissage;
        simulateur.ajouterEvenement(new Remplissage(dateRemplissage, this));
    }

    public void remplir(long date, Simulateur simulateur) {
        simulateur.ajouterEvenement(new Remplissage(date, this));
    }

    public abstract String getImagePath();

    public abstract double getVitesse(NatureTerrain terrain);

    public abstract boolean peutSeDeplacer(NatureTerrain terrain);

    public abstract boolean peutRemplir(Case position);

    public abstract boolean doitSePositionnerSurEau();

    @Override
    public String toString() {
        return "Robot [position=" + position
                + ", capaciteReservoir=" + capaciteReservoir
                + ", quantiteEau=" + quantiteEau
                + ", vitesse=" + vitesse
                + ", tempsRemplissage=" + tempsRemplissage
                + ", tempsVersment=" + tempsVersment
                + ", quantiteVersment=" + quantiteVersment + "]";
    }
}
