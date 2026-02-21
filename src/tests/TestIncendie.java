package tests;

import donnees.carte.*;
import donnees.incendie.Incendie;

import java.util.HashSet;

public class TestIncendie {
    public static void main(String[] args) {
        // Test 1 : Incendies identiques
        System.out.println("=== Test 1: Incendies identiques ===");
        Case case1 = new Case(1, 1, NatureTerrain.FORET);
        Case case2 = new Case(1, 1, NatureTerrain.FORET);
        Incendie incendie1 = new Incendie(case1, 100);
        Incendie incendie2 = new Incendie(case2, 100);

        System.out.println("equals: " + incendie1.equals(incendie2));
        System.out.println("hashCode1: " + incendie1.hashCode());
        System.out.println("hashCode2: " + incendie2.hashCode());

        HashSet<Incendie> set = new HashSet<>();
        set.add(incendie1);
        set.add(incendie2);
        System.out.println("Taille du HashSet: " + set.size()); // Devrait être 1

        // Test 2 : Incendies différents
        System.out.println("\n=== Test 2: Incendies différents ===");
        Case case3 = new Case(2, 2, NatureTerrain.EAU);
        Incendie incendie3 = new Incendie(case3, 100);

        System.out.println("equals différents: " + incendie1.equals(incendie3));
        System.out.println("hashCode1: " + incendie1.hashCode());
        System.out.println("hashCode3: " + incendie3.hashCode());

        set.add(incendie3);
        System.out.println("Taille du HashSet après ajout: " + set.size()); // Devrait être 2
    }
}