package parcours;

import java.util.LinkedList;
import donnees.carte.*;

public class Chemin {
        
    private LinkedList<CaseTemps> cheminCases;

    public Chemin() {
        this.cheminCases = new LinkedList<>();
    }


    public void addElement(Case c, long t) {
        this.cheminCases.add(new CaseTemps(c, t));
    }




    public Chemin copieChemin(){
        Chemin cheminCopy = new Chemin();
        for(CaseTemps elem : this.cheminCases){
            cheminCopy.addElement(elem.getCaseCourante(), elem.getTemps());
        }
        return cheminCopy;
    }

    public LinkedList<CaseTemps> getCheminCases() {
        return cheminCases;
    }

    @Override
    public String toString() {
        return "Chemin{" +
                "cheminCases=" + cheminCases +
                '}';
    }

}


