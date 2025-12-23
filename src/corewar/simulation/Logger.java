import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
/**
 *Gère l’affichage et la sauvegarde des logs des combats.
 */
public class Logger {
    private boolean logToFile; 
    private PrintWriter writer;  

    /**
     * les niveaux de logs
     */
    public enum LogLevel {
        INFO, WARNING, ERROR
    }
    /**
     * Constructeur de la classe
     * @param logToFile 
     */
    public Logger(boolean logToFile, String fileName) {
        this.logToFile = logToFile;
        
        if (logToFile) {
            try {
                writer = new PrintWriter(new FileWriter(fileName, true)); // Mode append (ajout)
            } catch (IOException e) {
                System.err.println("Erreur lors de l'ouverture du fichier log : " + e.getMessage());
                this.logToFile = false; // Désactiver l’écriture dans le fichier en cas d’erreur
            }
        }
    }
    /**
     * Méthode pour écrire un log avec un niveau spécifique
     * @param level le niveau de log
     * @param message le contenu du log
     */
    public void log(LogLevel level, String message) {
        String logMessage = "[" + LocalDateTime.now() + "] [" + level + "] " + message;
        /**
         * Affichage dans la console
         */
        System.out.println(logMessage);
        /**
         * Écriture dans le fichier si activé
         */
        if (logToFile && writer != null) {
            writer.println(logMessage);
            writer.flush();
        }
    }
    /**
     * Ferme proprement le fichier de log s'il est utilisé
     */
    public void close() {
        if (logToFile && writer != null) {
            writer.close();
        }
    }
}