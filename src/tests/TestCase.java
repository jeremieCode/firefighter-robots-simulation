package tests;

import donnees.carte.Case;
import donnees.carte.NatureTerrain;

public class TestCase {

    public static void main(String[] args) {
        // Test 1: Créer une Case avec des valeurs valides
        testCaseCreationValide();

        // Test 2: Créer une Case avec des coordonnées négatives
        testCaseCreationCoordonneesNegatives();

        // Test 3: Créer une Case avec une nature nulle
        testCaseCreationNatureNulle();

        // Test 4: Tester la méthode toString()
        testToString();

        // Test 5: Tester la méthode equals() avec deux objets égaux
        testEqualsAvecObjetsEgaux();

        // Test 6: Tester la méthode equals() avec des objets différents
        testEqualsAvecObjetsDifferents();

        // Test 7: Tester la méthode equals() avec un objet de type différent
        testEqualsAvecObjetTypeDifferent();

        // Test 8: Tester la méthode equals() avec la même instance
        testEqualsAvecMemeInstance();
    }

    // Test 1: Créer une Case avec des valeurs valides
    public static void testCaseCreationValide() {
        System.out.println("Test 1: Test de création d'une Case valide");
        Case case1 = new Case(3, 5, NatureTerrain.TERRAIN_LIBRE);
        assert case1.getLigne() == 3 : "Erreur: La ligne devrait être 3.";
        assert case1.getColonne() == 5 : "Erreur: La colonne devrait être 5.";
        assert case1.getNature() == NatureTerrain.TERRAIN_LIBRE : "Erreur: La nature devrait être TERRAIN_LIBRE.";
        System.out.println("Test passé");
    }

    // Test 2: Créer une Case avec des coordonnées négatives
    public static void testCaseCreationCoordonneesNegatives() {
        System.out.println("Test 2: Test de création d'une Case avec coordonnées négatives");
        try {
            new Case(-1, 4, NatureTerrain.EAU);
            assert false : "Erreur: Une exception IllegalArgumentException devrait être lancée.";
        } catch (IllegalArgumentException e) {
            assert e.getMessage().equals("Les coordonées d'une case dovent être positives.") : "Erreur: Message d'exception incorrect.";
            System.out.println("Test passé");
        }
    }

    // Test 3: Créer une Case avec une nature nulle
    public static void testCaseCreationNatureNulle() {
        System.out.println("Test 3: Test de création d'une Case avec nature nulle");
        try {
            new Case(3, 5, null);
            assert false : "Erreur: Une exception NullPointerException devrait être lancée.";
        } catch (NullPointerException e) {
            assert e.getMessage().equals("La nature de la case ne peut pas être nulle.") : "Erreur: Message d'exception incorrect.";
            System.out.println("Test passé");
        }
    }

    // Test 4: Tester la méthode toString()
    public static void testToString() {
        System.out.println("Test 4: Test de la méthode toString()");
        Case case2 = new Case(2, 4, NatureTerrain.EAU);
        String expectedToString = "Case[ligne=[2], colonne=4, nature=EAU]";
        assert case2.toString().equals(expectedToString) : "Erreur: La méthode toString() retourne une valeur incorrecte.";
        System.out.println("Test passé");
    }

    // Test 5: Tester la méthode equals() avec deux objets égaux
    public static void testEqualsAvecObjetsEgaux() {
        System.out.println("Test 5: Test de la méthode equals() avec deux objets égaux");
        Case case3a = new Case(1, 2, NatureTerrain.EAU);
        Case case3b = new Case(1, 2, NatureTerrain.EAU);
        assert case3a.equals(case3b) : "Erreur: Les objets doivent être égaux.";
        System.out.println("Test passé");
    }

    // Test 6: Tester la méthode equals() avec des objets différents
    public static void testEqualsAvecObjetsDifferents() {
        System.out.println("Test 6: Test de la méthode equals() avec des objets différents");
        Case case4a = new Case(1, 2, NatureTerrain.EAU);
        Case case4b = new Case(2, 3, NatureTerrain.FORET);
        assert !case4a.equals(case4b) : "Erreur: Les objets ne doivent pas être égaux.";
        System.out.println("Test passé");
    }

    // Test 7: Tester la méthode equals() avec un objet de type différent
    public static void testEqualsAvecObjetTypeDifferent() {
        System.out.println("Test 7: Test de la méthode equals() avec un objet de type différent");
        Case case5 = new Case(1, 1, NatureTerrain.EAU);
        String notACase = "Test";
        assert !case5.equals(notACase) : "Erreur: La comparaison avec un String doit retourner false.";
        System.out.println("Test passé");
    }

    // Test 8: Tester la méthode equals() avec la même instance
    public static void testEqualsAvecMemeInstance() {
        System.out.println("Test 8: Test de la méthode equals() avec la même instance");
        Case case6 = new Case(3, 3, NatureTerrain.EAU);
        assert case6.equals(case6) : "Erreur: L'objet doit être égal à lui-même.";
        System.out.println("Test passé");
    }
}
