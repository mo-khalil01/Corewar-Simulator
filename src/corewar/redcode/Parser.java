package corewar.redcode;
import corewar.marsvm.Instruction;
import java.util.List;

/**
 * la classe Parser permet de parser un fichier RedCode
 */
public class Parser {
    // Classe analyse le code source et extrait les instructions
    /**
     * la méthode parse permet de parser un fichier RedCode
     * @param lines la liste des lignes du fichier
     * @return le programme RedCode 
     */
    public static Program parse(List<String> lines) {
        Program program = new corewar.redcode.Program();

        for (String line : lines) {
            line = line.trim().toUpperCase();
            if (line.isEmpty() || line.startsWith(";")) {
                continue;
            }
            /*String ligne = "MOV 0 1";
            String[] partss = ligne.split(" ");
            System.out.println(Arrays.toString(partss));
        //["MOV", "0,", "1"]*/
        
            //String[] parts = line.split("\\s+|,");
            //String[] parts = line.split("\\s+|, ");
            
            /*if (parts.length > 3) {
                throw new IllegalArgumentException("Format invalide : " + line);
            }*/

            // separer les parties
            String[] parts = line.split("[ ,]+");
            if (parts.length < 2) {
                throw new IllegalArgumentException("Instruction invalide : " + line);
            }

            String opcode = parts[0];
            int operandA;
            int operandB;

            try {
                // operandA = Integer.parseInt(parts[1].replace(",", ""));
                operandA = Integer.parseInt(parts[1]);
                //operandB = Integer.parseInt(parts[2].replace(",", ""));
                operandB = (parts.length >= 3) ? Integer.parseInt(parts[2]) : 0;
                System.out.println(opcode + " " + operandA + " " + operandB);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Operand Invalide dans la ligne : " + line);
            }
        
            // Créer une instruction et l'ajouter au programme
            program.addInstruction(new Instruction(opcode, operandA, operandB));
        }

        return program;
    }
}
