package tests;

import simulation.Simulateur;
import gui.GUISimulator;
import java.awt.Color;

public class TestScenario1 {

    public static void main(String[] args) {
        GUISimulator gui = new GUISimulator(800, 600, Color.BLACK);
        Simulateur simulateur = new Simulateur(gui, "cartes/carteSujet.map");
        // Test sans passer par les événements
        simulateur.scenario1();
        // Test en passant par les événements
        // simulateur.scenario1Bis();
    }
}
