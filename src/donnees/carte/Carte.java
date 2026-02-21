package donnees.carte;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Objects;
import java.util.List;

public class Carte {
    
    // je l'aurais bien rendu finial mais si on fait on est obligé 
    // de l'initialiser dans le constructeur ce qui ne nous est pas permis par l'ULM
    private int tailleCases;
    private Case[][] cases;


    public Carte(int nbLignes, int nbColonnes, int tailleCases) {
        if (nbLignes < 0 || nbColonnes < 0 || tailleCases < 0) {
            throw new IllegalArgumentException("Le nombres de lignes, de colonnes, et la taille des cases doit être positives.");
        }
        this.tailleCases = tailleCases;
        this.cases = new Case[nbLignes][nbColonnes];
    }

    public Carte(Carte carte) {
        if (carte == null) {
            throw new IllegalArgumentException("La carte ne peut pas être null");
        }
        this.tailleCases = carte.tailleCases;
        this.cases = new Case[carte.getNbLignes()][carte.getNbColonnes()];
        for (int i = 0; i < carte.getNbLignes(); i++) {
            for (int j = 0; j < carte.getNbColonnes(); j++) {
                this.cases[i][j] = new Case(carte.getCase(i, j));
            }
        }
    }

    public void setCase(Case nouvelleCase) {
        if (nouvelleCase == null) {
            throw new IllegalArgumentException("La case ne peut pas être null");
        }
        int lig = nouvelleCase.getLigne();
        int col = nouvelleCase.getColonne();
        this.cases[lig][col] = nouvelleCase;
    }


    public int getNbLignes() {
        return this.cases.length;
    }


    public int getNbColonnes() {
        return this.cases[0].length;
    }


    public int getTailleCases() {
        return this.tailleCases;
    }


    public Case getCase(int lig, int col) {
        if (lig < 0 || lig >= getNbLignes() || col < 0 || col >= getNbColonnes()) {
            throw new IllegalArgumentException("Coordonnées de case invalides");
        }
        return this.cases[lig][col];
    }


    public Direction getDirection(Case currentCase, Case destination) {
        if (currentCase == null || destination == null) {
            throw new IllegalArgumentException("La case source ou la destination ne peut pas être null");
        }
        int currentLine = currentCase.getLigne();
        int currentColumn = currentCase.getColonne();
        int destinationLine = destination.getLigne();
        int destinationColumn = destination.getColonne();
    
        if (currentLine == destinationLine && currentColumn == destinationColumn) {
            throw new IllegalArgumentException("La case source et la destination sont identiques");
        } else if (currentLine == destinationLine) {
            if (currentColumn < destinationColumn) {
                return Direction.EST;
            } else {
                return Direction.OUEST;
            }
        } else if (currentColumn == destinationColumn) {
            if (currentLine < destinationLine) {
                return Direction.SUD;
            } else {
                return Direction.NORD;
            }
        } else {
            throw new IllegalArgumentException("Les cases ne sont pas alignées horizontalement ou verticalement");
        }
    }


    public boolean voisinExiste(Case src, Direction dir){
        if (src == null || dir == null) {
            throw new IllegalArgumentException("La case source ou la direction ne peut pas être null");
        }
        int nouvLig = src.getLigne();
        int nouvCol = src.getColonne();

        switch (dir) {
            case NORD: 
                nouvLig--;
                break;
            case SUD: 
                nouvLig++;
                break;
            case EST:
                nouvCol++;
                break;
            case OUEST:
                nouvCol--;
                break;
            default:
            throw new IllegalArgumentException("La direction doit valoir: NORD ou SUD ou EST ou OUEST.");
        }

        return nouvLig >= 0 && nouvLig < getNbLignes() && 
               nouvCol >= 0 && nouvCol < getNbColonnes();  
    }


    public Case getVoisin(Case src, Direction dir){
        if (src == null || dir == null) {
            throw new IllegalArgumentException("La case source ou la direction ne peut pas être null");
        }
        if (!voisinExiste(src, dir)) {
            throw new IllegalArgumentException("Pas de voisin dans cette direction");
        }
        
        int nouvLig = src.getLigne();
        int nouvCol = src.getColonne();
        
        switch (dir) {
            case NORD: 
                nouvLig--; 
                break;
            case SUD: 
                nouvLig++; 
                break;
            case EST: 
                nouvCol++; 
                break;
            case OUEST: 
                nouvCol--; 
                break;
            default:
                throw new IllegalArgumentException("La direction doit valoir: NORD ou SUD ou EST ou OUEST.");
        }
        
        return cases[nouvLig][nouvCol];
    }

    public List<Case> listeDesVoisins(Case caseSource) {
        List<Case> list = new ArrayList<>();
        for (Direction dir : Direction.values()) {
            if (this.voisinExiste(caseSource, dir)){
                list.add(this.getVoisin(caseSource, dir));
            }
        }
        return list;
    }

    @Override
    public String toString(){
        // Car si on utilise juste un "String", vu que se sont des objets immuables, a chaque 
        // fois qu'on veut concaténer cela créer un nouvel objet... (pas ouf)
        StringBuilder resultat = new StringBuilder();

        resultat.append("Cartes[tailleCases=").append(this.tailleCases).append(", cases=\n");
        
        for (int i = 0; i < getNbLignes(); i++) {
            for (int j = 0; j < getNbColonnes(); j++) {
                if (cases[i][j] != null) {
                    resultat.append(cases[i][j].toString());
                } else {
                    resultat.append("null");
                }
                if (j < getNbColonnes() - 1) {
                    resultat.append(" ");
                }
            }
            if (i < getNbLignes() - 1) {
                resultat.append("\n");
            }
        }
        resultat.append("\n]");
    
        return resultat.toString();
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) { 
            return true;
        }
        if (!(other instanceof Carte)) {
            return false;
        }
        
        Carte c = (Carte) other;
        if (this.tailleCases != c.tailleCases) return false;
        if (getNbLignes() != c.getNbLignes() || getNbColonnes() != c.getNbColonnes()){
            return false;
        }
        
        for (int i = 0; i < getNbLignes(); i++) {
            for (int j = 0; j < getNbColonnes(); j++) {
                if (!Objects.equals(cases[i][j], c.cases[i][j])) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override
    public int hashCode() {
        return Objects.hash(tailleCases, Arrays.deepHashCode(cases));
    }
   
}
