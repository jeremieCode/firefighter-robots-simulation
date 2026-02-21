package donnees.carte;

public enum NatureTerrain {
    EAU,
    FORET, 
    ROCHE, 
    TERRAIN_LIBRE, 
    HABITAT;

    public String getImagePath() {
        switch (this) {
            case EAU :
                return "eau.png";
            case FORET :
                return "foret.png";
            case ROCHE :
                return "roche.png";
            case TERRAIN_LIBRE :
            return "terrain_libre.png";
            case HABITAT :
                return "habitat.png";
            default :
                throw new IllegalArgumentException("Cette nature de terrrain n'as pas d'image");
        }
    }
}
