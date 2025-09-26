import java.io.IOException;

/**
 * Test pour l'exercice 1 - Génération de base
 * @author Étudiant
 */
public class TestExercice1 {

    public static void main(String[] args) {
        System.out.println("=== EXERCICE 1 - Test de génération de base ===\n");

        try {
            // Création du générateur
            GenerateData generator = new GenerateData();

            // Test 1: Configuration par défaut
            System.out.println("Test 1: Configuration par défaut");
            generator.addDataColumn(0.0, 10.0, false); // Colonne linéaire
            generator.addDataColumn(5.0, 25.0, true);  // Colonne aléatoire
            generator.displayColumnsInfo();
            generator.writeDataFile("exercice1_test1.txt");

            System.out.println();

            // Test 2: Modification du nombre de lignes
            System.out.println("Test 2: Avec 20 lignes");
            GenerateData generator2 = new GenerateData();
            generator2.setNumberOfLines(20);
            generator2.addDataColumn(0.0, 5.0, false);   // X linéaire
            generator2.addDataColumn(10.0, 50.0, true);  // Y aléatoire
            generator2.addDataColumn(-10.0, 10.0, true); // Z aléatoire
            generator2.displayColumnsInfo();
            generator2.writeDataFile("exercice1_test2.txt");

            System.out.println();

            // Test 3: Uniquement des colonnes aléatoires
            System.out.println("Test 3: Colonnes uniquement aléatoires");
            GenerateData generator3 = new GenerateData();
            generator3.setNumberOfLines(15);
            generator3.addDataColumn(0.0, 1.0, true);    // Première colonne aléatoire
            generator3.addDataColumn(100.0, 200.0, true); // Deuxième colonne aléatoire
            generator3.displayColumnsInfo();
            generator3.writeDataFile("exercice1_test3.txt");

            System.out.println();

            // Test 4: Test d'erreur (aucune colonne)
            System.out.println("Test 4: Test de gestion d'erreur");
            try {
                GenerateData generatorError = new GenerateData();
                generatorError.writeDataFile("erreur.txt");
            } catch (IllegalStateException e) {
                System.out.println("Erreur correctement capturée: " + e.getMessage());
            }

            System.out.println("\n=== Tous les tests de l'exercice 1 terminés avec succès ===");

        } catch (IOException e) {
            System.err.println("Erreur d'E/S: " + e.getMessage());
        }
    }
}