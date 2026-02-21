package parcours;
import donnees.carte.*;

public class CaseTemps {
    private Case caseCourante;
    private long temps;

    public CaseTemps(Case caseCourante, long temps) {
        this.caseCourante = caseCourante;
        this.temps = temps;
    }

    public Case getCaseCourante() {
        return caseCourante;
    }

    public long getTemps() {
        return temps;
    }

    @Override
    public String toString() {
        return "CaseTemps{" +
                "caseCourante=" + caseCourante +
                ", temps=" + temps +
                '}';
    }
}

