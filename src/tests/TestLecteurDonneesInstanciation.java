package tests;
import io.LecteurDonnees;
import simulation.DonneesSimulation;
import java.io.FileNotFoundException;
import java.util.zip.DataFormatException;

public class TestLecteurDonneesInstanciation {
    public static void main(String[] args) {
        if (args.length < 1) {
            System.out.println("Syntaxe: java TestLecteurDonneesInstanciation <nomDeFichier>");
            System.exit(1);
        }
        
        try {
            // Création d'une instance de DonneesSimulation
            DonneesSimulation donnees = LecteurDonnees.creeDonnees(args[0]);
            
            // Affichage des données
            System.out.println("\n== Affichage des données instanciées ==");
            System.out.println(donnees.toString());
            
        } catch (FileNotFoundException e) {
            System.out.println("fichier " + args[0] + " inconnu ou illisible");
        } catch (DataFormatException e) {
            System.out.println("\n\t**format du fichier " + args[0] + " invalide: " + e.getMessage());
        }
    }
}