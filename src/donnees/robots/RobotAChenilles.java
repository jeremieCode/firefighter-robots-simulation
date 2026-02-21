package donnees.robots;

import donnees.carte.*;

public class RobotAChenilles extends RobotTerrestre {

    private static final int CAPACITE_RESERVOIR = 2000;
    private static final int TEMPS_REMPLISSAGE = 300; // 5 min en secondes
    private static final int TEMPS_VERSEMENT = 8;
    private static final int QUANTITE_VERSEMENT = 100;
    private static final double VITESSE_DEFAUT = 60.0;
    private static final double VITESSE_MAX = 80.0;
    private static final double COEFFICIENT_FORET = 0.5;

    public RobotAChenilles(Case position, Carte carte, double vitesse) {
        super(position, carte, CAPACITE_RESERVOIR, Math.min(vitesse, VITESSE_MAX),
                TEMPS_REMPLISSAGE, TEMPS_VERSEMENT, QUANTITE_VERSEMENT);
    }

    public RobotAChenilles(Case position, Carte carte) {
        this(position, carte, VITESSE_DEFAUT);
    }

    @Override
    public double getVitesse(NatureTerrain terrain) {
        if (!peutSeDeplacer(terrain)) {
            return 0;
        }
        return terrain == NatureTerrain.FORET
                ? getVitesse() * COEFFICIENT_FORET
                : getVitesse();
    }

    @Override
    public String getImagePath() {
        return "robot_a_chenille.png";
    }

    @Override
    public boolean peutSeDeplacer(NatureTerrain terrain) {
        return terrain != NatureTerrain.EAU &&
                terrain != NatureTerrain.ROCHE;
    }

    @Override
    public String toString() {
        return "Robot à Chenilles [position=" + super.getPosition()
                + ", capaciteReservoir=" + super.getCapaciteReservoir()
                + ", quantiteEau=" + super.getQuantiteEau()
                + ", vitesse=" + super.getVitesse()
                + ", tempsRemplissage=" + super.getTempsRemplissage()
                + ", tempsVersment=" + super.getQuantiteVersment()
                + ", quantiteVersment=" + super.getQuantiteVersment() + "]";
    }
}
