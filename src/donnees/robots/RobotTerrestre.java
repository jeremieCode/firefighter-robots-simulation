package donnees.robots;

import donnees.carte.*;

public abstract class RobotTerrestre extends Robot {

    protected RobotTerrestre(Case position, Carte carte, int capaciteReservoir,
            double vitesse, int tempsRemplissage,
            int tempsVersment, int quantiteVersment) {
        super(position, carte, capaciteReservoir, vitesse,
                tempsRemplissage, tempsVersment, quantiteVersment);
    }

    @Override
    public boolean peutRemplir(Case position) {
        Carte carte = getCarte();
        for (Direction dir : Direction.values()) {
            if (carte.voisinExiste(position, dir)) {
                Case voisin = carte.getVoisin(position, dir);
                if (voisin.getNature() == NatureTerrain.EAU) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public boolean doitSePositionnerSurEau() {
        return false;
    }
}