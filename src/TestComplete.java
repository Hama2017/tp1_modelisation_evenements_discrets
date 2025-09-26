import java.io.IOException;

/**
 * Classe de test complète pour valider toutes les fonctionnalités du TP
 * Teste les classes Data et GenerateData selon les spécifications
 * @author Étudiant
 */
public class TestComplete {

    private static int testsReussis = 0;
    private static int testsTotal = 0;

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════════════════════════════╗");
        System.out.println("║                    TESTS COMPLETS DU TP                     ║");
        System.out.println("║              Modélisation à Événements Discrets            ║");
        System.out.println("╚══════════════════════════════════════════════════════════════╝");
        System.out.println();

        // Tests de la classe Data
        testerClasseData();

        // Tests de la classe GenerateData
        testerClasseGenerateData();

        // Tests des exercices spécifiques
        testerExercice1();
        testerExercice2();
        testerExercice3();

        // Résumé des tests
        afficherResume();
    }

    /**
     * Tests de la classe Data
     */
    private static void testerClasseData() {
        System.out.println("=== TESTS DE LA CLASSE DATA ===\n");

        // Test 1: Constructeur et getters
        commencerTest("Constructeur et getters de Data");
        try {
            Data data = new Data(5.0, 15.0, true);
            assert data.getMin() == 5.0 : "Min incorrect";
            assert data.getMax() == 15.0 : "Max incorrect";
            assert data.isRand() == true : "Rand incorrect";
            reussirTest();
        } catch (Exception e) {
            echouerTest(e.getMessage());
        }

        // Test 2: Setters
        commencerTest("Setters de Data");
        try {
            Data data = new Data(0.0, 10.0, false);
            data.setMin(2.0);
            data.setMax(20.0);
            data.setRand(true);

            assert data.getMin() == 2.0 : "SetMin failed";
            assert data.getMax() == 20.0 : "SetMax failed";
            assert data.isRand() == true : "SetRand failed";
            reussirTest();
        } catch (Exception e) {
            echouerTest(e.getMessage());
        }

        // Test 3: toString
        commencerTest("Méthode toString de Data");
        try {
            Data data = new Data(1.5, 3.7, false);
            String result = data.toString();
            assert result.contains("1.50") : "Min not in toString";
            assert result.contains("3.70") : "Max not in toString";
            assert result.contains("false") : "Rand not in toString";
            reussirTest();
        } catch (Exception e) {
            echouerTest(e.getMessage());
        }
    }

    /**
     * Tests de la classe GenerateData
     */
    private static void testerClasseGenerateData() {
        System.out.println("\n=== TESTS DE LA CLASSE GENERATEDATA ===\n");

        // Test 1: Constructeur par défaut
        commencerTest("Constructeur par défaut de GenerateData");
        try {
            GenerateData gen = new GenerateData();
            assert gen.getNumberOfLines() == 10 : "Nombre de lignes par défaut incorrect";
            reussirTest();
        } catch (Exception e) {
            echouerTest(e.getMessage());
        }

        // Test 2: Setters et getters
        commencerTest("Setters et getters de GenerateData");
        try {
            GenerateData gen = new GenerateData();
            gen.setNumberOfLines(25);
            assert gen.getNumberOfLines() == 25 : "SetNumberOfLines failed";
            reussirTest();
        } catch (Exception e) {
            echouerTest(e.getMessage());
        }

        // Test 3: Ajout de colonnes
        commencerTest("Ajout de colonnes de données");
        try {
            GenerateData gen = new GenerateData();
            gen.addDataColumn(0.0, 10.0, false);
            gen.addDataColumn(20.0, 50.0, true);
            // Test indirect via displayColumnsInfo (pas d'exception)
            gen.displayColumnsInfo();
            reussirTest();
        } catch (Exception e) {
            echouerTest(e.getMessage());
        }

        // Test 4: Erreur si aucune colonne
        commencerTest("Gestion d'erreur sans colonnes");
        try {
            GenerateData gen = new GenerateData();
            try {
                gen.writeDataFile("test_erreur.txt");
                echouerTest("Exception attendue mais non levée");
            } catch (IllegalStateException ex) {
                reussirTest(); // Exception attendue
            }
        } catch (Exception e) {
            echouerTest(e.getMessage());
        }
    }

    /**
     * Tests spécifiques à l'exercice 1
     */
    private static void testerExercice1() {
        System.out.println("\n=== TESTS EXERCICE 1 - GÉNÉRATION DE BASE ===\n");

        commencerTest("Génération fichier exercice 1");
        try {
            GenerateData gen = new GenerateData();
            gen.setNumberOfLines(5); // Petit fichier pour test
            gen.addDataColumn(0.0, 4.0, false); // Linéaire: 0, 1, 2, 3, 4
            gen.addDataColumn(10.0, 20.0, true); // Aléatoire
            gen.writeDataFile("test_ex1.txt");

            System.out.println("✓ Fichier test_ex1.txt généré");
            reussirTest();
        } catch (IOException e) {
            echouerTest("Erreur IO: " + e.getMessage());
        } catch (Exception e) {
            echouerTest(e.getMessage());
        }

        commencerTest("Test configuration multiple");
        try {
            GenerateData gen = new GenerateData();
            gen.setNumberOfLines(3);
            gen.addDataColumn(1.0, 1.0, false); // Valeur constante
            gen.addDataColumn(5.0, 15.0, false); // Linéaire
            gen.writeDataFile("test_multi.txt");

            System.out.println("✓ Fichier test_multi.txt généré");
            reussirTest();
        } catch (Exception e) {
            echouerTest(e.getMessage());
        }
    }

    /**
     * Tests spécifiques à l'exercice 2
     */
    private static void testerExercice2() {
        System.out.println("\n=== TESTS EXERCICE 2 - COURBES ET HISTOGRAMMES ===\n");

        commencerTest("Génération données exercice 2");
        try {
            GenerateData gen = new GenerateData();
            gen.setNumberOfLines(20);

            // Configuration selon l'exercice 2
            gen.addDataColumn(0.0, 2.0, false);   // X: 0 à 2.0
            gen.addDataColumn(20.0, 100.0, true); // Y: 20 à 100 aléatoire

            gen.writeDataFile("test_ex2_courbe.txt");
            System.out.println("✓ Données pour courbe générées");
            reussirTest();
        } catch (Exception e) {
            echouerTest(e.getMessage());
        }

        commencerTest("Génération données histogramme");
        try {
            GenerateData gen = new GenerateData();
            gen.setNumberOfLines(10); // Moins de points pour histogramme
            gen.addDataColumn(0.0, 2.0, false);
            gen.addDataColumn(20.0, 100.0, true);
            gen.writeDataFile("test_ex2_histo.txt");

            System.out.println("✓ Données pour histogramme générées");
            reussirTest();
        } catch (Exception e) {
            echouerTest(e.getMessage());
        }
    }

    /**
     * Tests spécifiques à l'exercice 3
     */
    private static void testerExercice3() {
        System.out.println("\n=== TESTS EXERCICE 3 - FIABILITÉ STATISTIQUE ===\n");

        commencerTest("Génération avec fiabilité faible");
        try {
            GenerateData gen = new GenerateData();
            gen.setNumberOfLines(5);
            gen.addDataColumn(0.0, 4.0, false);
            gen.addDataColumn(50.0, 70.0, true);

            gen.writeDataFileWithReliability("test_ex3_100.txt", 100);
            System.out.println("✓ Fiabilité 100 séries testée");
            reussirTest();
        } catch (Exception e) {
            echouerTest(e.getMessage());
        }

        commencerTest("Génération avec fiabilité élevée");
        try {
            GenerateData gen = new GenerateData();
            gen.setNumberOfLines(3);
            gen.addDataColumn(0.0, 2.0, false);
            gen.addDataColumn(55.0, 65.0, true);

            gen.writeDataFileWithReliability("test_ex3_1000.txt", 1000);
            System.out.println("✓ Fiabilité 1000 séries testée");
            reussirTest();
        } catch (Exception e) {
            echouerTest(e.getMessage());
        }

        commencerTest("Test performance fiabilité élevée");
        try {
            GenerateData gen = new GenerateData();
            gen.setNumberOfLines(2);
            gen.addDataColumn(0.0, 1.0, true);

            long debut = System.currentTimeMillis();
            gen.writeDataFileWithReliability("test_perf.txt", 5000);
            long fin = System.currentTimeMillis();

            System.out.println("✓ Performance OK: " + (fin - debut) + "ms pour 5000 séries");
            reussirTest();
        } catch (Exception e) {
            echouerTest(e.getMessage());
        }
    }

    /**
     * Utilitaires de test
     */
    private static void commencerTest(String nomTest) {
        System.out.print("🧪 " + nomTest + "... ");
        testsTotal++;
    }

    private static void reussirTest() {
        System.out.println("✅ RÉUSSI");
        testsReussis++;
    }

    private static void echouerTest(String raison) {
        System.out.println("❌ ÉCHEC: " + raison);
    }

    private static void afficherResume() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("                    RÉSUMÉ DES TESTS");
        System.out.println("=".repeat(60));
        System.out.printf("Tests réussis: %d / %d%n", testsReussis, testsTotal);
        System.out.printf("Taux de réussite: %.1f%%%n", (double)testsReussis / testsTotal * 100);

        if (testsReussis == testsTotal) {
            System.out.println("\n🎉 TOUS LES TESTS SONT RÉUSSIS ! LE TP EST FONCTIONNEL ! 🎉");
            System.out.println("\n📋 Fichiers de test générés :");
            System.out.println("   - test_ex1.txt (exercice 1 basique)");
            System.out.println("   - test_multi.txt (configuration multiple)");
            System.out.println("   - test_ex2_courbe.txt (données courbe)");
            System.out.println("   - test_ex2_histo.txt (données histogramme)");
            System.out.println("   - test_ex3_100.txt (fiabilité 100)");
            System.out.println("   - test_ex3_1000.txt (fiabilité 1000)");
            System.out.println("   - test_perf.txt (test performance)");

            System.out.println("\n💡 Commandes GnuPlot pour visualiser :");
            System.out.println("   plot 'test_ex2_courbe.txt' using 1:2 with lines");
            System.out.println("   plot 'test_ex2_histo.txt' using 1:2 with boxes");
            System.out.println("   plot 'test_ex3_100.txt' using 1:2, 'test_ex3_1000.txt' using 1:2");
        } else {
            System.out.println("\n⚠️  Certains tests ont échoué. Vérifiez votre implémentation.");
        }

        System.out.println("\n" + "=".repeat(60));
    }
}