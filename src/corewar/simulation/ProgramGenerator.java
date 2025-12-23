package corewar.simulation;

import corewar.redcode.Program;
import corewar.marsvm.Instruction;
import java.util.Random;

/**
 * la classe ProgramGenerator permet de generer des programmes aléatoires
 * 
 */
public class ProgramGenerator {
    /**
     * liste des opcodes disponibles
     */
    private static final String[] OPCODES = { "ADD", "SUB", "JMP", "JMZ", "DAT", "SPL"};

    /**
     * nombre maximum d'opérandes par instruction à ajuster selon la taille de la memoire 
     */
    private static final int MAX_OPERANDS = 100;
    /**
     * instance de Random pour générer des nombres aléatoires
     */
    private static final Random random = new Random();


    /**
     * Génère un programme aléatoire
     * 
     * @return un programme aléatoire
     */
    public static Program generateRandomProgram() {
        Program program = new Program();
        int length = random.nextInt(6) + 4; //entre 4 et 10 instructions
        // ajouter des instructions aléatoires
        for (int i = 0; i < length; i++) {
            program.addInstruction(generateRandomInstruction(length));
        }

        return program;
    }

    /**
     * Génère une instruction aléatoire
     * 
     * @param length la longueur du programme
     * @return une instruction aléatoire
     */
    private static Instruction generateRandomInstruction(int length) {
        String opcode = OPCODES[random.nextInt(OPCODES.length)];
        int operandA = random.nextInt(length);
        int operandB = random.nextInt(length);

        // Créer une instruction avec les opérandes aléatoires
        return new Instruction(opcode, operandA, operandB);
    }


    /**
     * Muter un programme en remplaçant une instruction par une nouvelle instruction aléatoire
     * 
     * @param program le programme à muter
     */
    public static Program mutate(Program program) {
        int index = random.nextInt(program.size());
        // Remplacer une instruction aléatoire par une nouvelle instruction
        program.getInstructions().set(index, generateRandomInstruction(program.size()));
        return program;
    }

    /**
     * Génère un programme aléatoire à partir de deux programmes parents
     * 
     * @param p1 le premier parent
     * @param p2 le deuxième parent
     * @return un programme enfant
     */
    public static Program crossover(Program p1, Program p2) {
        Program child = new Program();
        // Choisir un point de croisement aléatoire entre les deux parents
        int split = random.nextInt(Math.min(p1.size(), p2.size()));
        // Ajouter les instructions du premier parent jusqu'au point de croisement
        for (int i = 0; i < split; i++) {
            child.addInstruction(p1.getInstructions().get(i));
        }
        // Ajouter les instructions du deuxième parent après le point de croisement
        for (int i = split; i < p2.size(); i++) {
            child.addInstruction(p2.getInstructions().get(i));
        }
        return child;
    }
}