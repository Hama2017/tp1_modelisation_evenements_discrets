import java.io.IOException;

/**
 * Test pour l'exercice 3 - Fiabilité statistique
 * @author Étudiant
 */
public class TestExercice3 {

    public static void main(String[] args) {
        System.out.println("=== EXERCICE 3 - Amélioration de la fiabilité statistique ===\n");

        try {
            // Configuration pour l'exercice 3
            GenerateData generator = new GenerateData();
            generator.setNumberOfLines(11); // 0 à 10 sur l'axe X

            // Axe des abscisses : valeurs linéaires de 0 à 10
            generator.addDataColumn(0.0, 10.0, false);

            // Axe des ordonnées : valeurs aléatoires centrées autour de 60
            generator.addDataColumn(20, 100, true);

            System.out.println("Configuration pour l'exercice 3:");
            generator.displayColumnsInfo();
            System.out.println();

            // Génération avec différents niveaux de fiabilité
            System.out.println("Génération avec fiabilité 100 séries:");
            generator.writeDataFileWithReliability("exercice3_fiabilite_100.txt", 100);

            System.out.println("\nGénération avec fiabilité 1000 séries:");
            generator.writeDataFileWithReliability("exercice3_fiabilite_1000.txt", 1000);

            System.out.println("\nGénération avec fiabilité 10000 séries:");
            generator.writeDataFileWithReliability("exercice3_fiabilite_10000.txt", 10000);

            // Comparaison avec une génération simple
            System.out.println("\nGénération simple (1 série) pour comparaison:");
            generator.writeDataFile("exercice3_simple.txt");

            System.out.println("\n=== Instructions pour GnuPlot ===");
            System.out.println("Pour comparer les différentes fiabilités:");
            System.out.println("  gnuplot> plot 'exercice3_fiabilite_100.txt' using 1:2 with lines title 'Fiabilité 100', \\");
            System.out.println("                'exercice3_fiabilite_1000.txt' using 1:2 with lines title 'Fiabilité 1000', \\");
            System.out.println("                'exercice3_fiabilite_10000.txt' using 1:2 with lines title 'Fiabilité 10000'");

            System.out.println("\nPour voir l'amélioration de la stabilité:");
            System.out.println("  gnuplot> plot 'exercice3_simple.txt' using 1:2 with lines title 'Simple (instable)', \\");
            System.out.println("                'exercice3_fiabilite_10000.txt' using 1:2 with lines title 'Moyenné (stable)'");

            System.out.println("\nConfiguration d'affichage recommandée:");
            System.out.println("  gnuplot> set xlabel 'Lambda'");
            System.out.println("  gnuplot> set ylabel 'Des données aléatoires'");
            System.out.println("  gnuplot> set title 'Exercice 3 - Amélioration de la fiabilité'");
            System.out.println("  gnuplot> set yrange [56:64]");

            System.out.println("\n=== Analyse des résultats ===");
            System.out.println("- La fiabilité 100 montre encore des variations");
            System.out.println("- La fiabilité 1000 converge vers les valeurs moyennes");
            System.out.println("- La fiabilité 10000 produit des courbes très stables");
            System.out.println("- Plus la fiabilité augmente, plus les valeurs convergent vers la moyenne théorique");

            System.out.println("\n=== Exercice 3 terminé avec succès ===");

        } catch (IOException e) {
            System.err.println("Erreur d'E/S: " + e.getMessage());
        }
    }
}