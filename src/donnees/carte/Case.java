package donnees.carte;

import java.util.Objects;

public class Case {

    private final int ligne;
    private final int colonne;
    private final NatureTerrain nature;

    public Case(int ligne, int colonne, NatureTerrain nature) {

        if (ligne < 0 || colonne < 0) {
            throw new IllegalArgumentException("Les coordonées d'une case dovent être positives.");
        }
        if (nature == null) {
            throw new NullPointerException("La nature de la case ne peut pas être nulle.");
        }

        this.ligne = ligne;
        this.colonne = colonne;
        this.nature  = nature;
    }

    public Case(Case c){
        this(c.ligne, c.colonne, c.nature);
    }


    public int getLigne(){
        return this.ligne;
    }

    public int getColonne(){
        return this.colonne;
    }

    public NatureTerrain getNature(){
        return this.nature;
    }

    @Override
    public String toString(){
        return "Case[ligne=[" + ligne + "]" + ", colonne=" + colonne + ", nature=" + nature + "]";
    }

    @Override
    public boolean equals(Object other){
        // Si les identique en mémoire on n'a pas besoin de s'embêter à verifier (+ efficace) ...
        if (this == other) {
            return true;
        }
        if (!(other instanceof Case)) {
            return false;
        }
        Case c = (Case) other;
        return this.ligne == c.ligne &&
               this.colonne == c.colonne &&
               this.nature == c.nature;
    }

    @Override
    public int hashCode(){
        return Objects.hash(ligne, colonne, nature);
    }
}
