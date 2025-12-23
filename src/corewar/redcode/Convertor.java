package corewar.redcode;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;


/**
 * la classe Convertor permet de convertir un fichier RedCode en un programme
 */
public class Convertor {

    /**
     * la méthode assemble permet de convertir un fichier RedCode en un programme
     */
    public static Program assemble(String filePath) {
    
        Path path = Paths.get(filePath);
        //System.out.println("Chemin absolu : " + path.toAbsolutePath());
        if (!Files.exists(path) || !Files.isReadable(path)) 
        {
            
            throw new RuntimeException("Le fichier n'existe pas ou n'est pas lisible : " + filePath);
        }

        // Lire le fichier et le parser 
        try {
            List<String> lines = Files.readAllLines(path);
            System.out.println("Contenu du fichier : " + lines);
            return Parser.parse(lines);

        } catch (Exception e) {
            //throw new RuntimeException(e);
            throw new RuntimeException("Erreur d'assemblage du fichier : " + filePath, e);
        }
    }
}
