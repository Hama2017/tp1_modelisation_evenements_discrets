import java.io.IOException;

/**
 * Test pour l'exercice 2 - Génération de courbes et histogrammes
 * @author Étudiant
 */
public class TestExercice2 {

    public static void main(String[] args) {
        System.out.println("=== EXERCICE 2 - Génération de courbes et histogrammes ===\n");

        try {
            // Configuration selon les spécifications de l'exercice 2
            GenerateData generator = new GenerateData();
            generator.setNumberOfLines(100); // Plus de points pour de belles courbes

            // Axe des abscisses : valeurs entre 0 et 2.0 (non aléatoires)
            generator.addDataColumn(0.0, 2.0, false);

            // Axe des ordonnées : valeurs aléatoires entre 20 et 100
            generator.addDataColumn(20.0, 100.0, true);

            System.out.println("Configuration pour l'exercice 2:");
            generator.displayColumnsInfo();

            // Génération du fichier principal
            generator.writeDataFile("exercice2_courbe.txt");

            // Génération d'autres variantes pour comparaison
            System.out.println("\nGénération de variantes:");

            // Variante 1: Moins de points (pour histogramme)
            GenerateData generator2 = new GenerateData();
            generator2.setNumberOfLines(20);
            generator2.addDataColumn(0.0, 2.0, false);
            generator2.addDataColumn(20.0, 100.0, true);
            generator2.writeDataFile("exercice2_histogramme.txt");

            // Variante 2: Données plus lissées
            GenerateData generator3 = new GenerateData();
            generator3.setNumberOfLines(50);
            generator3.addDataColumn(0.0, 2.0, false);
            generator3.addDataColumn(40.0, 80.0, true); // Plage plus restreinte
            generator3.writeDataFile("exercice2_lisse.txt");

            System.out.println("\n=== Instructions pour GnuPlot ===");
            System.out.println("Pour tracer une courbe:");
            System.out.println("  gnuplot> plot 'exercice2_courbe.txt' using 1:2 with lines title 'Courbe'");
            System.out.println("\nPour tracer un histogramme:");
            System.out.println("  gnuplot> plot 'exercice2_histogramme.txt' using 1:2 with boxes title 'Histogramme'");
            System.out.println("\nPour tracer les deux ensemble:");
            System.out.println("  gnuplot> plot 'exercice2_courbe.txt' using 1:2 with lines title 'Ligne', \\");
            System.out.println("                'exercice2_histogramme.txt' using 1:2 with boxes title 'Barres'");
            System.out.println("\nPour personaliser:");
            System.out.println("  gnuplot> set xlabel 'Lambda'");
            System.out.println("  gnuplot> set ylabel 'Des données aléatoires'");
            System.out.println("  gnuplot> set title 'Exercice 2 - Courbes et Histogrammes'");

            System.out.println("\n=== Exercice 2 terminé avec succès ===");

        } catch (IOException e) {
            System.err.println("Erreur d'E/S: " + e.getMessage());
        }
    }
}