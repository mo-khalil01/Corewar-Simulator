package corewar.marsvm;

/**
 * cette classe represente une une instruction du langage RedCode
 * utiliser pour le jeu de corewar, elle est composé d'un opcode et deux operandes
 */
public class Instruction {

    /**
     * opcode de l'instuction par exemple("MOV", "ADD", ..)
     */
    private String opcode;
    /**
     * le premier operande de l'instruction
     */
    private int operandA;
    /**
     * le premier operande de l'instruction
     */
    private int operandB;

    /**
     * Constructeur de la classe {@code Instruction}.
     *
     * @param opcode    l'opcode de l'instruction.
     * @param operandA  le premier opérande.
     * @param operandB  le deuxième opérande.
     */
    public Instruction(String opcode, int operandA, int operandB){
        this.opcode = opcode;
        this.operandA = operandA;
        this.operandB = operandB;
    }

    /**
     * Retourne l'opcode de l'instruction
     * @return l'opcode de l'instruction
     */
    public String getOpcode() {
        return this.opcode;
    }

    /**
     * Retourne le premier opérande de l'instruction.
     *
     * @return Le premier opérande.
     */
    public int getOperandA() {
        return this.operandA;
    }

    /**
     * Retourne le deuxième opérande de l'instruction.
     *
     * @return Le deuxième opérande.
     */
    public int getOperandB() {
        return this.operandB;
    }

    /**
     * Retourne une representation de l'instruction sous forme
     * "opcode operandA, operadB"
     * @return une representation de l'instruction
     */
    @Override
    public String toString(){
        return opcode + " " + operandA + " " + operandB;
    }

}