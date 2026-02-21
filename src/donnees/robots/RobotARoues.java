package donnees.robots;

import donnees.carte.*;

public class RobotARoues extends RobotTerrestre {

    private static final int CAPACITE_RESERVOIR = 5000;
    private static final int TEMPS_REMPLISSAGE = 600; // 10 min en secondes
    private static final int TEMPS_VERSEMENT = 5;
    private static final int QUANTITE_VERSEMENT = 100;
    private static final double VITESSE_DEFAUT = 80.0;

    public RobotARoues(Case position, Carte carte, double vitesse) {
        super(position, carte, CAPACITE_RESERVOIR, Math.max(0, vitesse),
                TEMPS_REMPLISSAGE, TEMPS_VERSEMENT, QUANTITE_VERSEMENT);
    }

    public RobotARoues(Case position, Carte carte) {
        this(position, carte, VITESSE_DEFAUT);
    }

    @Override
    public double getVitesse(NatureTerrain terrain) {
        return peutSeDeplacer(terrain) ? super.getVitesse() : 0;
    }

    @Override
    public String getImagePath() {
        return "robot_a_roue.png";
    }

    @Override
    public boolean peutSeDeplacer(NatureTerrain terrain) {
        return terrain == NatureTerrain.TERRAIN_LIBRE ||
                terrain == NatureTerrain.HABITAT;
    }

    @Override
    public String toString() {
        return "Robot à roues [position=" + super.getPosition()
                + ", capaciteReservoir=" + super.getCapaciteReservoir()
                + ", quantiteEau=" + super.getQuantiteEau()
                + ", vitesse=" + super.getVitesse()
                + ", tempsRemplissage=" + super.getTempsRemplissage()
                + ", tempsVersment=" + super.getQuantiteVersment()
                + ", quantiteVersment=" + super.getQuantiteVersment() + "]";
    }
}
