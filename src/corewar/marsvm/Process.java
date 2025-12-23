package corewar.marsvm;

    /**
     * La classe représente un processus
     */
public class Process {

    /**
     * le pointeur indiquant de l'instruction en cours d'exécution
     */
    private int instructionPointer;

    /**
     * Constructeur de la classe Process
     * 
     * @param instructionPointer le pointeur d'instruction
     */
    public Process(int instructionPointer) {
        this.instructionPointer = instructionPointer;
    }

    /**
     * Retourne le pointeur du processus
     * 
     * @return le pointeur du processus
     */
    public int getInstructionPointer() {
        return this.instructionPointer;
    }

    /**
     * Définit le pointeur du processus
     * 
     * @param instructionPointer le pointeur d'instruction
     */
    public void setInstructionPointer(int instructionPointer) {
        this.instructionPointer = instructionPointer;
    }

    /**
     * Avance le pointeur d'instruction de manière circulaire
     * 
     * @param memorySize la taille de la mémoire
     */
    public void advance(int memorySize) {
        this.instructionPointer = (this.instructionPointer + 1) % memorySize;
    }

}