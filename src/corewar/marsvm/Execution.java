package corewar.marsvm;

//import marsvm.Instruction;
import java.util.LinkedList;
import java.util.Queue;

/**
 * la classe EXecution gere l'execution des instruction dans la memoire
 */
public class Execution {
    /**
     * la memoire de la machine MARS
     */
    private Memory memory;

    // private int instructionPointer = 0;

    /**
     * la queue de processus en cours d'execution
     */
    private Queue<Process> processQueue;
    /**
     * constructeur de la classe Execution
     *
     * @param memory la memoire
     */
    public Execution(Memory memory) {
        this.memory = memory;
        this.processQueue = new LinkedList<>();
    }


    /**
     * ajoute un processus à la queue d'execution
     *
     * @param process le processus à ajouter
     */
    public void addInitialProcess(int startAdress) {
        processQueue.add(new Process(startAdress));
    }

    /**
     * Executie l'l'instruction suivante dans la memoire
     *
     * @return true si la simulation doit continuer
     * false si la simulation doit areter
     */
    public boolean executeNextInstruction() {
        //verifier si la queue de processus est vide
        if (processQueue.isEmpty()) {
            return false;
        }

        //recuperer le processus en tete de la queue
        Process process = processQueue.poll();

        //recuperer le pointeur d'instruction du processus
        Instruction instr = memory.readInstruction(process.getInstructionPointer());

        switch(instr.getOpcode()) {
            case "MOV":
                memory.writeInstruction(instr.getOperandB(), memory.readInstruction(instr.getOperandA()), 0);
                process.advance(memory.getSize());
                break;
            case "ADD":
                int a = memory.readInstruction(instr.getOperandA()).getOperandA();
                int b = memory.readInstruction(instr.getOperandB()).getOperandA();
                memory.writeInstruction(instr.getOperandB(), new Instruction("DAT", a + b, 0), 0);
                process.advance(memory.getSize());
                break;
            case "SUB":
                int a2 = memory.readInstruction(instr.getOperandA()).getOperandA();
                int b2 = memory.readInstruction(instr.getOperandB()).getOperandA();
                memory.writeInstruction(instr.getOperandB(), new Instruction("DAT", b2 - a2, 0), 0);
                process.advance(memory.getSize());
                break;
            case "JMP":
                process.setInstructionPointer(instr.getOperandA());
                break;
            case "JMZ":
                int test = memory.readInstruction(instr.getOperandB()).getOperandA();
                // Si l'opérande A est 0, on saute à l'adresse de l'opérande B
                if (test == 0) {
                    process.setInstructionPointer(instr.getOperandA());
                } 
                // sinon, on avance  
                else {
                    process.advance(memory.getSize());
                }
                break;
            case "SPL":
                // Ajouter un nouveau processus à l'adresse spécifiée
                int newAddress = instr.getOperandA();
                process.advance(memory.getSize());
                processQueue.add(new Process(newAddress));
                break;
            case "DAT":
                // Ne rien faire : ce processus meurt (ne retourne pas dans la file)
                return true;
            default:
                throw new IllegalArgumentException("Instruction inconnue : " + instr.getOpcode());
        }
        // remettre le processus à la fin de la queue(i il n'est pas mort)
        processQueue.add(process);
        return true;

    }

  


    /**
     * verifie si la queue de processus est vide
     * @return true si la queue est vide false sinon
     */
    public boolean hasRunningProcesses() {
        return !processQueue.isEmpty();
    }
}