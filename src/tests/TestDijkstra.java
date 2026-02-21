package tests;

import simulation.Simulateur;
import gui.GUISimulator;
import java.awt.Color;

public class TestDijkstra {
    public static void main(String[] args) {
        GUISimulator gui = new GUISimulator(800, 600, Color.BLACK);
        Simulateur simulateur = new Simulateur(gui, "cartes/carteSujet.map");
        simulateur.testDijkstra();
    }
}