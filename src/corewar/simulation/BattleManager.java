package corewar.simulation;
import java.util.*;
import corewar.marsvm.*;
import corewar.marsvm.Process;
import corewar.redcode.Program;
import java.util.ArrayList;
/**
 * la classe BattleManager assure la gestion des combats entre programmes
 */

public class BattleManager{

  /**
   * la mémoire de la machine MARS
   */
  private Mars mars;
  /**
   * la liste des programmes
   */
  private ArrayList<Program> programs;
  /**
   * le nombre de cycles max
   */
  private int maxCycle;
  /**
   * la liste des adresses de départ
   */
  private final List<Integer> startAdresses = new ArrayList<>();
  /**
   * la liste des guerriers
   */
  private List<Warrior> warriors = new ArrayList<>(); // liste des guerriers

  /**
   * Constructeur de la classe
   * @param mars la mémoire virtuelle
   * @param programs liste de programmes
   * @param maxCycle le nombre de cycles
   */
  public BattleManager(Mars mars, ArrayList<Program> programs,int maxCycle){
    this.mars=mars;
    this.programs=new ArrayList<>(programs);
    this.maxCycle=maxCycle;

    // Initialisation des adresses de départ pour chaque programme
    // la mémoire est divisée en parties égales
    int spacing = mars.getMemorySize() / programs.size();
    for (int i = 0; i < programs.size(); i++) {
      int startAddress = i * spacing;
      startAdresses.add(startAddress);
      warriors.add(new Warrior(i + 1, startAddress)); // id = 1, 2, 3, etc.
    }
  }


  /**
   * Execute l'instruction courante
   * @param instr l'instruction à exécuter
   * @param process le processus en cours d'exécution
   * @param warrior le guerrier qui exécute l'instruction
   * @return true si le processus est toujours vivant, false sinon
   */ 
  private boolean executeInstruction(Instruction instr, Process process, Warrior warrior) {
    Memory memory = mars.getMemory();

    switch (instr.getOpcode()) {
        case "MOV":
            memory.writeInstruction(instr.getOperandB(), memory.readInstruction(instr.getOperandA()), warrior.getId());
            process.advance(memory.getSize());
            return true;
        case "ADD":
            int a = memory.readInstruction(instr.getOperandA()).getOperandA();
            int b = memory.readInstruction(instr.getOperandB()).getOperandA();
            memory.writeInstruction(instr.getOperandB(), new Instruction("DAT", a + b, 0), warrior.getId());
            process.advance(memory.getSize());
            return true;
        case "SUB":
            int a2 = memory.readInstruction(instr.getOperandA()).getOperandA();
            int b2 = memory.readInstruction(instr.getOperandB()).getOperandA();
            memory.writeInstruction(instr.getOperandB(), new Instruction("DAT", b2 - a2, 0), warrior.getId());
            process.advance(memory.getSize());
            return true;
        case "JMP":
            process.setInstructionPointer(instr.getOperandA());
            return true;
        case "JMZ":
            int test = memory.readInstruction(instr.getOperandB()).getOperandA();
            if (test == 0) {
                process.setInstructionPointer(instr.getOperandA());
            } else {
                process.advance(memory.getSize());
            }
            return true;
        case "SPL":
            process.advance(memory.getSize());
            warrior.addProcess(instr.getOperandA());
            return true;
        case "DAT":
            return false; // processus meurt
        default:
            throw new IllegalArgumentException("Instruction inconnue : " + instr.getOpcode());
    }
}


  /**
   *Charge les programmes et lance le combat entre programmes.
   */
  public void runBattle(){
    mars.loadProgram(programs, startAdresses);

    int cycle = 0;
    while (hasLivingWarriors() && cycle < maxCycle) {
        System.out.println("Cycle: " + cycle);

        for (Warrior warrior : warriors) {
            if (!warrior.isAlive()) continue;

            Process process = warrior.NextProcess();
            Instruction instr = mars.getMemory().readInstruction(process.getInstructionPointer());

            boolean alive = executeInstruction(instr, process, warrior);
            if (alive) {
                warrior.returnProcess(process);
            }

            // Affichage mémoire après chaque instruction 
            MemoryVisualizer.displayMemory(mars.getMemory());
        }

        cycle++;
    }
    System.out.println("Combat terminé après " + cycle + " cycles.");
    //mars.run(maxCycle);      
  }


  /**
   * verifie si le guerrier est vivant
   * @return true si le guerrier est vivant false sinon
   */
  private boolean hasLivingWarriors() {
    return warriors.stream().anyMatch(Warrior::isAlive);
  }



  /**
   * Retourne le gagnant de la partie
   * @param programs liste de programmes
   */
public Program getWinner(ArrayList<Program>programs){
    Program gagnant=null;
    int maxCount = 0; // 

    for(int i=0; i<programs.size(); i++){
      // compter le nombre d'instructions actives(différentes de "DAT") pour le programme courant
      int activeCount=countActiveInstructions(programs.get(i), startAdresses.get(i));
      // si le nombre d'instructions actives est supérieur au maximum trouvé jusqu'à présent
      if(activeCount>maxCount){
        // mettre à jour le maximum et designe ce programme comme le  gagnant potentiel
        maxCount = activeCount;
        gagnant=programs.get(i);
      }
    }
    return gagnant;
  }
  /**
   * calcule le nombre d'instructions différentes de "DAT" que contient un programme
   * @param program que on souhaite comter les instructions actives
   * @param startAddress l'adresse de départ du programme
   * @return Le nombre d'instructions non-DAT appartenant à ce programme en mémoire.
   */
  private int countActiveInstructions(Program program, int startAddress) {
    // compteur d'instructions actives
    int count = 0;
    // recuperer la taille du programme
    int size = program.getInstructions().size();
    // recuperer la mémoire de la machine MARS
    Memory memory = mars.getMemory();


    for (int i = 0; i < size; i++) {
        Instruction instr = mars.getMemory().readInstruction(i);
        if (!instr.getOpcode().equals("DAT")) {
            count++;
        }
    }
    return count;  
    

  }
 
}