package corewar.evolution;

import corewar.redcode.Program;
import corewar.simulation.ProgramGenerator;
import corewar.marsvm.Mars;
import corewar.simulation.BattleManager;

import java.util.*;

/**
 * la classe GeneticAlgorithm implémente un algorithme génétique pour
 */
public class GeneticAlgorithm {
    /**
     * la taille de la population
     */
    private int populationSize;
    /**
     * le nombre de générations
     */
    private int generations;
    /**
     * la taille de la mémoire
     */
    private int memorySize;
    /**
     * le nombre maximum de cycles
     */
    private int maxCycle;

    /**
     * Constructeur de la classe GeneticAlgorithm
     *
     * @param populationSize la taille de la population
     * @param generations le nombre de générations
     * @param memorySize la taille de la mémoire
     * @param maxCycle le nombre maximum de cycles
     */
    public GeneticAlgorithm(int populationSize, int generations, int memorySize, int maxCycle) {
        this.populationSize = populationSize;
        this.generations = generations;
        this.memorySize = memorySize;
        this.maxCycle = maxCycle;
    }

    /**
     * Exécute l'algorithme génétique
     *
     * @return le meilleur programme trouvé
     */
    public Program run() {
        // Initialisation de la population
        List<Program> population = new ArrayList<>();
        // Génération de la population initiale
        for (int i = 0; i < populationSize; i++) {
            population.add(ProgramGenerator.generateRandomProgram());
        }

        // Exécution de l'algorithme génétique
        for (int gen = 0; gen < generations; gen++) {
            System.out.println("\n\uD83C\uDF31 Génération " + gen);
            
            Map<Program, Integer> scores = new HashMap<>();
            for (Program p : population) {
                List<Program> opponents = pickRandomOpponents(p, population);
                int score = evaluateFitness(p, opponents);
                scores.put(p, score);
            }

            List<Program> nextGen = new ArrayList<>();
            List<Program> elite = selectTop(scores, populationSize / 4);
            nextGen.addAll(elite);

            // Remplissage de la prochaine génération
            Random rand = new Random();
            // tant que la taille de la prochaine génération est inférieure à la taille de la population
            while (nextGen.size() < populationSize) {
                Program p1 = elite.get(rand.nextInt(elite.size()));
                Program p2 = elite.get(rand.nextInt(elite.size()));
                Program child = ProgramGenerator.crossover(p1, p2);
                ProgramGenerator.mutate(child);
                nextGen.add(child);
            }
            // Remplacement de la population actuelle par la prochaine génération
            population = nextGen;
        }
        // Sélection du meilleur programme de la dernière génération
        return selectTop(population, 1).get(0);
    }
    
    /**
     * Sélectionne aléatoirement 3 adversaires pour un programme donné
     *
     * @param self le programme pour lequel sélectionner des adversaires
     * @param population la population de programmes
     * @return une liste de 3 programmes adversaires
     */
    private List<Program> pickRandomOpponents(Program self, List<Program> population) {
        List<Program> copy = new ArrayList<>(population);
        copy.remove(self);
        Collections.shuffle(copy);
        return copy.subList(0, Math.min(3, copy.size()));
    }

    /**
     * Évalue la performance d'un programme en le faisant s'affronter contre une liste d'adversaires
     *
     * @param candidate le programme à évaluer
     * @param opponents la liste d'adversaires
     * @return le score du programme
     */
    private int evaluateFitness(Program candidate, List<Program> opponents) {
        int score = 0;
        for (Program opponent : opponents) {
            List<Program> duel = Arrays.asList(candidate, opponent);
            Mars mars = new Mars(memorySize);
            BattleManager battle = new BattleManager(mars, new ArrayList<>(duel), maxCycle);
            battle.runBattle();
            Program winner = battle.getWinner(new ArrayList<>(duel));
            if (winner == candidate) score++;
        }
        return score;
    }

    /**
     * Sélectionne les meilleurs programmes en fonction de leur score
     *
     * @param scores une map contenant les programmes et leurs scores
     * @param count le nombre de programmes à sélectionner
     * @return une liste des meilleurs programmes
     */
    private List<Program> selectTop(Map<Program, Integer> scores, int count) {
        return scores.entrySet().stream()
                .sorted((a, b) -> b.getValue() - a.getValue())
                .limit(count)
                .map(Map.Entry::getKey)
                .toList();
    }

    /**
     * Sélectionne les meilleurs programmes de la population
     *
     * @param population la population de programmes
     * @param count le nombre de programmes à sélectionner
     * @return une liste des meilleurs programmes
     */
    private List<Program> selectTop(List<Program> population, int count) {
        Map<Program, Integer> scores = new HashMap<>();
        for (Program p : population) {
            scores.put(p, evaluateFitness(p, pickRandomOpponents(p, population)));
        }
        return selectTop(scores, count);
    }
}