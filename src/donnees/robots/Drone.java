package donnees.robots;

import donnees.carte.*;

public class Drone extends Robot {

    private static final int CAPACITE_RESERVOIR = 10000;
    private static final int TEMPS_REMPLISSAGE = 1800; // 30 min en secondes
    private static final int TEMPS_VERSEMENT = 30;
    private static final int QUANTITE_VERSEMENT = 10000;
    private static final double VITESSE_DEFAUT = 100.0;
    private static final double VITESSE_MAX = 150.0;

    public Drone(Case position, Carte carte, double vitesse) {
        super(position, carte, CAPACITE_RESERVOIR, Math.min(vitesse, VITESSE_MAX),
                TEMPS_REMPLISSAGE, TEMPS_VERSEMENT, QUANTITE_VERSEMENT);
    }

    public Drone(Case position, Carte carte) {
        this(position, carte, VITESSE_DEFAUT);
    }

    @Override
    public double getVitesse(NatureTerrain terrain) {
        return super.getVitesse(); // indépendant du terrain
    }

    @Override
    public String getImagePath() {
        return "drone.png";
    }

    @Override
    public boolean peutSeDeplacer(NatureTerrain terrain) {
        return true; // peut aller n'importe où
    }

    @Override
    public boolean peutRemplir(Case position) {
        return position.getNature() == NatureTerrain.EAU;
    }

    @Override
    public boolean doitSePositionnerSurEau() {
        return true;
    }

    @Override
    public String toString() {
        return "Drone [position=" + super.getPosition()
                + ", capaciteReservoir=" + super.getCapaciteReservoir()
                + ", quantiteEau=" + super.getQuantiteEau()
                + ", vitesse=" + super.getVitesse()
                + ", tempsRemplissage=" + super.getTempsRemplissage()
                + ", tempsVersment=" + super.getQuantiteVersment()
                + ", quantiteVersment=" + super.getQuantiteVersment() + "]";
    }
}
