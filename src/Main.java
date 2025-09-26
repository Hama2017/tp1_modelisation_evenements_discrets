import java.util.Scanner;

public class Main {

    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════════════════════════════╗");
        System.out.println("║                    TP MODÉLISATION À ÉVÉNEMENTS DISCRETS    ║");
        System.out.println("║                              GnuPlot                        ║");
        System.out.println("╚══════════════════════════════════════════════════════════════╝");
        System.out.println();

        boolean continuer = true;

        while (continuer) {
            afficherMenu();
            int choix = lireChoix();

            System.out.println();

            switch (choix) {
                case 1:
                    executerExercice1();
                    break;
                case 2:
                    executerExercice2();
                    break;
                case 3:
                    executerExercice3();
                    break;
                case 4:
                    executerTousLesExercices();
                    break;
                case 5:
                    demonstrationInteractive();
                    break;
                case 0:
                    continuer = false;
                    System.out.println("Au revoir !");
                    break;
                default:
                    System.out.println("Choix invalide. Veuillez réessayer.");
            }

            if (continuer) {
                System.out.println("\nAppuyez sur Entrée pour continuer...");
                scanner.nextLine();
            }
        }

        scanner.close();
    }

    private static void afficherMenu() {
        System.out.println("┌─────────────────────────────────────┐");
        System.out.println("│              MENU PRINCIPAL         │");
        System.out.println("├─────────────────────────────────────┤");
        System.out.println("│ 1. Exercice 1 - Génération de base │");
        System.out.println("│ 2. Exercice 2 - Courbes/Histogr.   │");
        System.out.println("│ 3. Exercice 3 - Fiabilité stat.    │");
        System.out.println("│ 4. Exécuter tous les exercices     │");
        System.out.println("│ 5. Démonstration interactive       │");
        System.out.println("│ 0. Quitter                         │");
        System.out.println("└─────────────────────────────────────┘");
        System.out.print("Votre choix : ");
    }

    private static int lireChoix() {
        try {
            String input = scanner.nextLine();
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static void executerExercice1() {
        System.out.println("🚀 Exécution de l'Exercice 1...");
        TestExercice1.main(new String[0]);
    }

    private static void executerExercice2() {
        System.out.println("🚀 Exécution de l'Exercice 2...");
        TestExercice2.main(new String[0]);
    }

    private static void executerExercice3() {
        System.out.println("🚀 Exécution de l'Exercice 3...");
        TestExercice3.main(new String[0]);
    }

    private static void executerTousLesExercices() {
        System.out.println("🚀 Exécution de tous les exercices...\n");

        System.out.println("│ EXERCICE 1 │");
        System.out.println("└────────────┘");
        TestExercice1.main(new String[0]);

        System.out.println("\n│ EXERCICE 2 │");
        System.out.println("└────────────┘");
        TestExercice2.main(new String[0]);

        System.out.println("\n│ EXERCICE 3 │");
        System.out.println("└────────────┘");
        TestExercice3.main(new String[0]);

        System.out.println("\n✅ Tous les exercices terminés !");
    }

    private static void demonstrationInteractive() {
        System.out.println("🎯 Démonstration Interactive");
        System.out.println("─────────────────────────────");

        try {
            GenerateData generator = new GenerateData();

            System.out.print("Nombre de lignes à générer (défaut 10): ");
            String input = scanner.nextLine();
            if (!input.trim().isEmpty()) {
                int lignes = Integer.parseInt(input);
                generator.setNumberOfLines(lignes);
            }

            boolean ajouterColonnes = true;
            int numColonne = 1;

            while (ajouterColonnes) {
                System.out.println("\n--- Configuration Colonne " + numColonne + " ---");

                System.out.print("Valeur minimale: ");
                double min = Double.parseDouble(scanner.nextLine());

                System.out.print("Valeur maximale: ");
                double max = Double.parseDouble(scanner.nextLine());

                System.out.print("Génération aléatoire ? (o/n, défaut n): ");
                String randInput = scanner.nextLine().toLowerCase();
                boolean rand = randInput.equals("o") || randInput.equals("oui");

                generator.addDataColumn(min, max, rand);

                System.out.print("Ajouter une autre colonne ? (o/n): ");
                String continuerInput = scanner.nextLine().toLowerCase();
                ajouterColonnes = continuerInput.equals("o") || continuerInput.equals("oui");
                numColonne++;
            }

            System.out.print("\nNom du fichier à générer (défaut demo.txt): ");
            String filename = scanner.nextLine();
            if (filename.trim().isEmpty()) {
                filename = "demo.txt";
            }

            System.out.println("\nConfiguration finale:");
            generator.displayColumnsInfo();

            System.out.print("\nGénérer avec fiabilité statistique ? (o/n): ");
            String fiabiliteInput = scanner.nextLine().toLowerCase();

            if (fiabiliteInput.equals("o") || fiabiliteInput.equals("oui")) {
                System.out.print("Nombre de séries pour la fiabilité (défaut 1000): ");
                String seriesInput = scanner.nextLine();
                int series = seriesInput.trim().isEmpty() ? 1000 : Integer.parseInt(seriesInput);
                generator.writeDataFileWithReliability(filename, series);
            } else {
                generator.writeDataFile(filename);
            }

            System.out.println("\n✅ Fichier généré avec succès !");
            System.out.println("💡 Commande GnuPlot suggérée:");
            System.out.println("   plot '" + filename + "' using 1:2 with lines title 'Ma courbe'");

        } catch (Exception e) {
            System.err.println("❌ Erreur: " + e.getMessage());
        }
    }
}