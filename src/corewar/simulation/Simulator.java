package corewar.simulation;

import java.io.*;
import java.util.*;
import java.util.Scanner;
import corewar.marsvm.Mars;
import corewar.redcode.Program;
import corewar.redcode.Parser;
import corewar.redcode.Convertor;
import corewar.marsvm.MemoryVisualizer;
import corewar.marsvm.Instruction;
import corewar.evolution.GeneticAlgorithm;

/**
 * cette classe permet de lancer une simulation de notre jeu
 */

public class Simulator {

    /**
     * Charge des programmes RedCode à partir d'une liste de fichiers
     * @param filePaths Liste des chemins des fichiers RedCode
     * @return Liste des programmes compilés
     */
    private static ArrayList<Program> loadProgramsFromFiles(List<String> filePaths) {
        ArrayList<Program> programs = new ArrayList<>();

        for (String path : filePaths) {
            try {
                //List<String> lines = readFile(path);
                //Program program = Parser.parse(lines);
                Program program = Convertor.assemble(path);
                programs.add(program);
                System.out.println("Programme chargé depuis : " + path);
            } catch (IllegalArgumentException e) {
                System.err.println("Erreur de parsing dans le fichier : " + path + " - " + e.getMessage());
            }
        }
        return programs;
    }

    /**
     * Lit un fichier RedCode et retourne une liste de ses lignes
     * @param filePath Chemin du fichier
     * @return Liste des lignes du fichier
     * @throws IOException si la lecture échoue
     */
    private static List<String> readFile(String filePath) {
        List<String> lines = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                lines.add(line);
            }
        } catch (IOException e) {
            System.err.println("Erreur de lecture du fichier : " + filePath + " - " + e.getMessage());
        }
        return lines;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Choix des paramètres
        System.out.println("Taille de la mémoire ? (par défaut 100)");
        int memorySize = readInt(scanner, 100);

        System.out.println("Nombre de cycles max par combat ? (par défaut 100)");
        int maxCycle = readInt(scanner, 100);

        System.out.println("Taille de la population initiale ? (par défaut 10)");
        int populationSize = readInt(scanner, 10);

        System.out.println("Nombre de générations ? (par défaut 20)");
        int generations = readInt(scanner, 20);

        // Lancer l'algorithme génétique
        System.out.println("\n\uD83D\uDD04 Lancement de l'évolution génétique...");
        GeneticAlgorithm ga = new GeneticAlgorithm(populationSize, generations, memorySize, maxCycle);
        Program best = ga.run();

        // Générer un adversaire aléatoire
        Program adversaire = ProgramGenerator.generateRandomProgram();

        // Lancer une bataille entre le meilleur programme évolué et un adversaire
        Mars mars = new Mars(memorySize);
        ArrayList<Program> programs = new ArrayList<>(Arrays.asList(best, adversaire));

        BattleManager battleManager = new BattleManager(mars, programs, maxCycle);
        battleManager.runBattle();

        Program winner = battleManager.getWinner(programs);
        System.out.println("\n\uD83C\uDFC6 Le gagnant est : " + (winner == best ? "Programme évolué " : "Adversaire aléatoire "));

        System.out.println("\n\uD83D\uDCC3 Code du programme évolué :");
        for (Instruction instr : best.getInstructions()) {
            System.out.println(instr);
        }

        System.out.println("\n\uD83D\uDC41\uFE0F État final de la mémoire :");
        MemoryVisualizer.displayMemory(mars.getMemory());
    }

    /**
     * Lit un entier à partir de l'entrée standard, avec une valeur par défaut
     * @param scanner Scanner pour lire l'entrée
     * @param defaultValue Valeur par défaut si l'entrée est vide ou invalide
     * @return L'entier lu ou la valeur par défaut
     */
    private static int readInt(Scanner scanner, int defaultValue) {
        String input = scanner.nextLine();
        try {
            return input.isEmpty() ? defaultValue : Integer.parseInt(input);
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }

    /*public static void main(String[] args) {
        Mars mars = new Mars(100); // Initialisation de la mémoire virtuelle

        // Définir les fichiers contenant les programmes RedCode
        //List<String> redcodeFiles = Arrays.asList("redcodeFiles/program1.red", "redcodeFiles/program2.red");

        // Charger les programmes
        //ArrayList<Program> programs = loadProgramsFromFiles(redcodeFiles);

        // Générer des programmes aléatoires
        ArrayList<Program> programs = new ArrayList<>();
        programs.add(ProgramGenerator.generateRandomProgram());
        programs.add(ProgramGenerator.generateRandomProgram());


        if (programs.size() < 2) {
            System.err.println("Erreur : Il faut au moins deux programmes pour une bataille !");
            return;
        }

        Scanner scanner = new Scanner(System.in);
        System.out.println("Combien de cycles voulez-vous exécuter ? (par défaut 10)");
        String nbCycles = scanner.nextLine(); 

        // Lancer directement une bataille sans liste intermédiaire
        BattleManager battleManager = new BattleManager(mars, programs, nbCycles.isEmpty() ? 10 : Integer.parseInt(nbCycles));
        battleManager.runBattle();

        // Afficher le gagnant
        Program winner = battleManager.getWinner(programs);
        System.out.println("Le gagnant est : " + (winner != null ? winner: "Aucun gagnant"));

        System.out.println("État final de la mémoire :");
        MemoryVisualizer.displayMemory(mars.getMemory());
    }*/
}
