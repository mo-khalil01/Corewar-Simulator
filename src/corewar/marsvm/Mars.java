package corewar.marsvm;

//import marsvm.MemoryVisualizer;
import corewar.redcode.Program;

import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/**
 * la classe MArs representera la machine virtuele de la simulation de corewar
 * elle gere la memoir, l'execution des programme et le deroulement de la simulation
 */
public class Mars {
    /**
     * La memoire de la machine Mars
     */
    private Memory memory;



    /**
     * le moteur d'execution des instructions
     */
    private Execution engine;

    /**
     * la liste des processus en cours d'execution
     */
    //private Queue<Process> processes;

    /**
     * Constructeur de la classe Mars
     *
     * @param memorySize la taille de la memoire de la machine MARS
     */
    public Mars(int memorySize) {
        this.memory = new Memory(memorySize);
        this.engine = new Execution(memory);
        // this.processes = new LinkedList<>();
    }


    /**
     * charge une liste de programmes dans la memoir.
     *
     * @param programs liste des programmes à charger
     * @param startAddress adresse de depart dans la memoire
     */
    public void loadProgram(List<Program> programs, List<Integer> startAddress) {
        
        int offset = memory.getSize() / programs.size();
        int startAdress = 0;
        for (int i = 0; i < programs.size(); i++) {
            Program program = programs.get(i);
            int ownerId = i + 1; // ID du propriétaire (1 à n)
            memory.loadProgram(program, startAdress, ownerId);
            engine.addInitialProcess(startAdress); // un processus pour chaque programme
            startAdress += offset;
        }
    }

    /**
     * execute un nombre de cycles de la simulation
     *
     * @param cycles le nombre de cycles à executer    
    */
    public void run(int maxcycles) {
        int cycle = 0;
        while (engine.hasRunningProcesses() && cycle < maxcycles) {
            System.out.println("Cycle: " + cycle);
            engine.executeNextInstruction();

            MemoryVisualizer.displayMemory(memory);

            try {
                Thread.sleep(1000); // Pause de 100 ms pour la visualisation
            } catch (InterruptedException e) {
                System.err.println("Erreur de pause : " + e.getMessage());
            }

            cycle++;
        }
        System.out.println("Simulation terminée après " + cycle + " cycles.");
    }

    /**
     * retourne la memoire de la machine MARS
     *
     * @return la memoire de la machine MARS
     */
    public Memory getMemory() {
        return this.memory;
    }

    /**
     * retourne la taille de la memoire de la machine MARS
     *
     * @return la taille de la memoire de la machine MARS
     */
    public int getMemorySize() {
        return this.memory.getSize();
    }

    
}