package corewar.marsvm;

/**
 * La classe MemoryCell représente une cellule de mémoire dans la machine MARS.
 */
public class MemoryCell {
    /**
     * instruction stockée dans la cellule de mémoire.
     */
    private Instruction instruction;

    /**
     * identifiant du propriétaire de la cellule de mémoire.
     */
    private int ownerId;

    /**
     * Constructeur de la classe MemoryCell.
     *
     * @param instruction l'instruction à stocker dans la cellule de mémoire.
     * @param ownerId     l'identifiant du propriétaire de la cellule de mémoire.
     */
    public MemoryCell(Instruction instruction, int ownerId) {
        this.instruction = instruction;
        this.ownerId = ownerId;
    }

    /**
     * recuperel'instruction stockée dans la cellule de mémoire.
     */
    public Instruction getInstruction() {
        return instruction;
    }


    /**
     * Modifie l'instruction stockée dans la cellule de mémoire.
     *
     * @param instruction l'instruction à stocker dans la cellule de mémoire.
     */
    public void setInstruction(Instruction instruction) {
        this.instruction = instruction;
    }

    /**
     * Récupère l'identifiant du propriétaire de la cellule de mémoire.
     *
     * @return l'identifiant du propriétaire de la cellule de mémoire.
     */
    public int getOwnerId() {
        return ownerId;
    }

    /**
     * Modifie l'identifiant du propriétaire de la cellule de mémoire.
     *
     * @param ownerId l'identifiant du propriétaire de la cellule de mémoire.
     */
    public void setOwnerId(int ownerId) {
        this.ownerId = ownerId;
    }
}