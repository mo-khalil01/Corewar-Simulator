package corewar.marsvm;


//import marsvm.Instruction;

public class MemoryVisualizer {
    
    private static final int MEMORY_WIDTH = 20;

//    public MemoryVisualizer(Memory memory) {
//        this.memory = memory;
//    }
    // codes ANSI 
    private static final String RESET = "\u001B[0m";
    private static final String RED   = "\u001B[41m";
    private static final String BLUE  = "\u001B[44m";


    public static void displayMemory(Memory memory) {
        System.out.println("\n=== État de la mémoire MARS ===");
        //int size = memory.getSize();

        for (int i = 0; i < memory.getSize(); i++) {
            MemoryCell cell = memory.getCell(i);
            String symbol = getSymbol(cell.getInstruction());
            String color = getColor(cell.getOwnerId());

            System.out.print(color + symbol + RESET + " ");

            if ((i + 1) % MEMORY_WIDTH == 0) {
                System.out.println();
            }
        }
        System.out.println("\n===============================");
    }

    private static String getSymbol(Instruction instruction) {
        switch (instruction.getOpcode()) {
            case "MOV": return "M";
            case "ADD": return "A";
            case "SUB": return "S";
            case "JMP": return "J";
            case "JMZ": return "Z";
            case "DAT": return "D";
            case "SPL": return "*";
            default: return ".";
        }
    }

    private static String getColor(int ownerId) {
        switch (ownerId) {
            case 1: return RED;
            case 2: return BLUE;
            // Ajoutez d'autres couleurs pour d'autres propriétaires si nécessaire
            default: return RESET; // Couleur par défaut
        }
    }
    
}