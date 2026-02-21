package tests;

import java.awt.Color;

import simulation.*;
import gui.*;

public class Main {

    public static void main(String[] args) {

        String fichierCarte = args.length > 0 ? "cartes/" + args[0] : "cartes/carteSujet.map";

            GUISimulator gui = new GUISimulator(800, 600, Color.BLACK);
            new Simulateur(gui, fichierCarte);
    }
}