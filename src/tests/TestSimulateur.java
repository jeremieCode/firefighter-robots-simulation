package tests;

import java.awt.Color;
import gui.GUISimulator;
import simulation.Simulateur;

public class TestSimulateur {
    public static void main(String[] args) {
        GUISimulator gui = new GUISimulator(800, 600, Color.BLACK);
        new Simulateur(gui, "cartes/carteSujet.map");
    }
}
