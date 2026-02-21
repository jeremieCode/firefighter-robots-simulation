package donnees.robots;

import donnees.carte.*;

public class RobotAPattes extends Robot {

    private static final int CAPACITE_RESERVOIR = Integer.MAX_VALUE; // "infini"
    private static final int TEMPS_REMPLISSAGE = 0; // pas de remplissage
    private static final int TEMPS_VERSEMENT = 1;
    private static final int QUANTITE_VERSEMENT = 10;
    private static final double VITESSE_BASE = 30.0; // km/h
    private static final double VITESSE_ROCHE = 10.0; // km/h

    /**
     * Construit un robot à pattes avec une vitesse personnalisée.
     * La vitesse est plafonnée à VITESSE_BASE (30 km/h) quelle que soit la
     * case de départ. Le plafond VITESSE_ROCHE est appliqué dynamiquement
     * dans getVitesse(terrain) au moment du calcul de chemin.
     */
    public RobotAPattes(Case position, Carte carte, double vitesse) {
        super(position, carte, CAPACITE_RESERVOIR,
                Math.min(vitesse, VITESSE_BASE),
                TEMPS_REMPLISSAGE, TEMPS_VERSEMENT, QUANTITE_VERSEMENT);
    }

    public RobotAPattes(Case position, Carte carte) {
        this(position, carte, VITESSE_BASE);
    }

    @Override
    public double getVitesse(NatureTerrain terrain) {
        if (!peutSeDeplacer(terrain)) {
            return 0;
        }
        double vitesseNominale = super.getVitesse(); // en m/s
        if (terrain == NatureTerrain.ROCHE) {
            return Math.min(vitesseNominale, VITESSE_ROCHE / 3.6);
        }
        return vitesseNominale;
    }

    @Override
    public String getImagePath() {
        return "robot_a_pattes.png";
    }

    @Override
    public boolean peutSeDeplacer(NatureTerrain terrain) {
        return terrain != NatureTerrain.EAU;
    }

    @Override
    public boolean peutRemplir(Case position) {
        return true; // réservoir "infini", jamais besoin de se remplir
    }

    @Override
    public boolean doitSePositionnerSurEau() {
        return false;
    }

    @Override
    public void remplirReservoir() {
        // ne rien faire; réservoir considéré toujours plein
    }

    @Override
    public void deverserEau(int volume) {
        // ne rien faire; on ne diminue pas le réservoir "infini"
    }

    @Override
    public String toString() {
        return "Robot à pattes [position=" + super.getPosition()
                + ", capaciteReservoir=" + super.getCapaciteReservoir()
                + ", quantiteEau=" + super.getQuantiteEau()
                + ", vitesse=" + super.getVitesse()
                + ", tempsRemplissage=" + super.getTempsRemplissage()
                + ", tempsVersment=" + super.getQuantiteVersment()
                + ", quantiteVersment=" + super.getQuantiteVersment() + "]";
    }
}
