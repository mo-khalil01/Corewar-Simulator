package corewar.marsvm;
import corewar.redcode.Program;

//import marsvm.Instruction;
import java.util.List;

/**
 * La classe représente la mémoire de la machine MARS dans le jeu Corewar.
 * Elle stocke un tableau d'instructions Redcode.
 */
public class Memory {
    /**
     * le tableau de celles de mémoire 
     */
    private MemoryCell[] memory;

    /**
     * constructeur de la classe Memory
     *
     * @param size la taille de la memoire ou le nombre d'instruction
     */
    public Memory(int size){
        this.memory = new MemoryCell[size];

        // Initialiser la mémoire avec des instructions "DAT" (Data)
        for (int i = 0; i < size; i++) {
            memory[i] = new MemoryCell(new Instruction("DAT", 0, 0),0);
        }
    }

    /**
     * charge un programme dans la memoire à partir d'une adresse de depart
     * les du programme sotn copiée dans la memoire, en utilisant
     * une adressage circulaire pour eviter le depasement de la memoire
      * @param program le programme à charger
     * @param startAdress adresse de depart dans la memoire
     */
    public void loadProgram(Program program, int startAdress, int ownerId){
        List<Instruction> instructions = program.getInstructions();
        for(int i = 0; i < instructions.size(); i++){
            // calculer l'adresse circulaire
            int addr = (i + startAdress) % memory.length;
            memory[addr] = new MemoryCell(instructions.get(i), ownerId);
        }
    }


    /**
     * récupère la cellule de mémoire à une adresse donnée
     * 
     * @param adress l'adresse de la cellule de mémoire à récupérer
     * @return la cellule de mémoire à l'adresse donnée
     */
    public MemoryCell getCell(int adress){
        return memory[fixAddress(adress)];
    }

    /**
     * fixe l'adresse pour qu'elle soit dans les limites de la mémoire
     * 
     * @param adress l'adresse à fixer
     * @return l'adresse fixée
     */
    private int fixAddress(int adress){
        int size = memory.length;
        return ((adress % size) + size) % size;
    }

    /**
     * lit une instruction dans la memoire à une adresse donnée
     * 
     * @param adress l'adresse de l'instruction à lire
     * @return l'instruction à l'adresse donnée
     */
    public Instruction readInstruction(int adress){
        Instruction instr = getCell(adress).getInstruction();
        if(instr == null) {
            throw new IllegalArgumentException("Instruction à l'adresse " + adress + " est nulle.");
        }
        return instr;
    }


    /**
     * écrit une instruction dans la memoire à une adresse donnée
     *
     *
     * @param adress l'adresse ou ecrire l'instruction
     * @param instruction l'instruction à ecrire
     * */
    public void writeInstruction(int adress, Instruction instruction, int ownerId){
        memory[fixAddress(adress)] = new MemoryCell(instruction, ownerId);
    }

  

    /**
     * Retourne la taille de la memoire
     * 
     * @return la taille de la memoire
     */
    public int getSize() {
        return this.memory.length;
    }
}