import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;

/**
 * Classe principale pour générer des fichiers de données
 * Version avec moyenne cumulative pour l'exercice 3
 * Formule: moyenne_i = ((moyenne_(i-1) × (i-1)) + valeur_i) / i
 * @author Étudiant
 */
public class GenerateData {
    private int numberOfLines;
    private ArrayList<Data> columns;
    private Random random;

    /**
     * Constructeur par défaut
     * Initialise numberOfLines à 10 et crée la liste des colonnes
     */
    public GenerateData() {
        this.numberOfLines = 10;
        this.columns = new ArrayList<>();
        this.random = new Random();
    }

    /**
     * Getter pour numberOfLines
     * @return le nombre de lignes
     */
    public int getNumberOfLines() {
        return numberOfLines;
    }

    /**
     * Setter pour numberOfLines
     * @param numberOfLines le nouveau nombre de lignes
     */
    public void setNumberOfLines(int numberOfLines) {
        this.numberOfLines = numberOfLines;
    }

    /**
     * Ajoute une nouvelle colonne de données
     * @param min valeur minimale de la colonne
     * @param max valeur maximale de la colonne
     * @param rand true pour génération aléatoire, false pour linéaire
     */
    public void addDataColumn(double min, double max, boolean rand) {
        columns.add(new Data(min, max, rand));
    }

    /**
     * Génère un fichier de données selon les colonnes définies
     * @param filename nom du fichier à créer
     * @throws IOException si erreur d'écriture
     */
    public void writeDataFile(String filename) throws IOException {
        if (columns.isEmpty()) {
            throw new IllegalStateException("Aucune colonne n'a été définie");
        }

        System.out.println("Répertoire de travail: " + System.getProperty("user.dir"));

        try (FileWriter writer = new FileWriter(filename)) {
            for (int line = 0; line < numberOfLines; line++) {
                for (int col = 0; col < columns.size(); col++) {
                    Data data = columns.get(col);
                    double value;

                    if (data.isRand()) {
                        // Génération aléatoire entre min et max
                        value = data.getMin() + random.nextDouble() * (data.getMax() - data.getMin());
                    } else {
                        // Génération linéaire basée sur le nombre de lignes
                        double interval = (data.getMax() - data.getMin()) / (numberOfLines - 1);
                        value = data.getMin() + line * interval;
                    }

                    writer.write(String.format("%.6f", value));
                    if (col < columns.size() - 1) {
                        writer.write("\t");
                    }
                }
                writer.write("\n");
            }
        }

        System.out.println("Fichier généré: " + filename + " (" + numberOfLines + " lignes, " + columns.size() + " colonnes)");
    }

    /**
     * NOUVELLE VERSION avec moyenne cumulative (Exercice 3)
     * Formule: moyenne_i = ((moyenne_(i-1) × (i-1)) + valeur_i) / i
     * @param filename nom du fichier à créer
     * @param nbSeries nombre de séries à moyenner
     * @throws IOException si erreur d'écriture
     */
    public void writeDataFileWithReliability(String filename, int nbSeries) throws IOException {
        if (columns.isEmpty()) {
            throw new IllegalStateException("Aucune colonne n'a été définie");
        }

        System.out.println("Génération avec fiabilité statistique (" + nbSeries + " séries) - Moyenne cumulative...");

        // Matrice pour stocker les moyennes cumulatives
        double[][] cumulativeAverages = new double[numberOfLines][columns.size()];

        // Génération série par série avec mise à jour de la moyenne cumulative
        for (int series = 1; series <= nbSeries; series++) {
            // Affichage du progrès tous les 10%
            if (series % (Math.max(nbSeries / 10, 1)) == 0) {
                System.out.print(".");
            }

            // Réinitialisation du générateur avec un seed unique pour cette série
            random = new Random(series);

            // Génération d'une série complète
            for (int line = 0; line < numberOfLines; line++) {
                for (int col = 0; col < columns.size(); col++) {
                    Data data = columns.get(col);
                    double newValue;

                    if (data.isRand()) {
                        // Génération aléatoire
                        newValue = data.getMin() + random.nextDouble() * (data.getMax() - data.getMin());
                    } else {
                        // Génération linéaire (identique pour toutes les séries)
                        double interval = (data.getMax() - data.getMin()) / (numberOfLines - 1);
                        newValue = data.getMin() + line * interval;
                    }

                    // CALCUL DE LA MOYENNE CUMULATIVE
                    // Formule: moyenne_i = ((moyenne_(i-1) × (i-1)) + nouvelle_valeur) / i
                    if (series == 1) {
                        // Première série : la moyenne = la première valeur
                        cumulativeAverages[line][col] = newValue;
                    } else {
                        // Séries suivantes : application de la formule de moyenne cumulative
                        double previousAverage = cumulativeAverages[line][col];
                        cumulativeAverages[line][col] = ((previousAverage * (series - 1)) + newValue) / series;
                    }
                }
            }
        }

        System.out.println(); // Nouvelle ligne après les points de progression

        // Écriture du fichier final avec les moyennes cumulatives finales
        try (FileWriter writer = new FileWriter(filename)) {
            for (int line = 0; line < numberOfLines; line++) {
                for (int col = 0; col < columns.size(); col++) {
                    writer.write(String.format("%.6f", cumulativeAverages[line][col]));
                    if (col < columns.size() - 1) {
                        writer.write("\t");
                    }
                }
                writer.write("\n");
            }
        }

        System.out.println("Fichier avec fiabilité généré: " + filename + " (" + nbSeries + " séries moyennées - méthode cumulative)");
    }

    /**
     * Affiche les informations sur les colonnes configurées
     */
    public void displayColumnsInfo() {
        System.out.println("Configuration actuelle:");
        System.out.println("- Nombre de lignes: " + numberOfLines);
        System.out.println("- Nombre de colonnes: " + columns.size());
        for (int i = 0; i < columns.size(); i++) {
            Data data = columns.get(i);
            System.out.printf("  Colonne %d: [%.2f - %.2f] %s%n",
                    i + 1, data.getMin(), data.getMax(),
                    data.isRand() ? "(aléatoire)" : "(linéaire)");
        }
    }
}