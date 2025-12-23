package corewar.redcode;

import corewar.marsvm.Instruction;
import java.util.ArrayList;
import java.util.List;

/**
 * la classe Program represente un programme en langage RedCode
 * elle contient une liste d'instructions
 */
public class Program{
    /**
     * la liste des instructions du programme
     */
    private List<Instruction> instructions;

    /**
     * Constructeur de la classe Program
     * 
     */
    public Program(){
        this.instructions = new ArrayList<>();

    }

    /**
     * Ajoute une instruction à la liste des instructions du programme
     */
    public void addInstruction(Instruction instr){
        instructions.add(instr);
        
    }

    /**
     * Retourne la liste des instructions du programme
     */
    public List<Instruction> getInstructions() {
        return instructions;
    }

    /**
     * Retourne une instruction à un index donné
     * 
     * @param index l'index de l'instruction
     * @return l'instruction à l'index donné
     */
    public Instruction getInstructionAt(int index) {
        if (index >= 0 && index < instructions.size()) {
            return instructions.get(index);
        }
        return null;

    }
    

    /**
     * Retourne la taille de la liste des instructions
     * 
     * @return la taille de la liste des instructions
     */
    public int size() {
        return instructions.size();
    }

   
}
