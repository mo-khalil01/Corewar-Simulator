package corewar.marsvm;

import java.util.LinkedList;
import java.util.Queue;


/**
 * la classe Warrior represente un guerrier dans le jeu corewar
 * elle gere les processus du guerrier et son id
 */
public class Warrior {
    /**
     * le id du guerrier
     */
    private int id;
    /**
     * liste des processus du guerrier
     */
    private final Queue<Process> processes;

    /**
     * Constructeur de la classe Warrior
     *
     * @param id le id du guerrier
     * @param startAdress l'adresse de départ du guerrier
     */
    public Warrior(int id, int startAdress) {
        this.id = id;
        this.processes = new LinkedList<>();
        // Ajout d'un processus initial pour le guerrier
        this.processes.add(new Process(startAdress));
    }

    /**
     * Retourne le nom du guerrier
     *
     * @return le nom du guerrier
     */
    public int getId() {
        return this.id;
    }

    /**
     * verifie si le guerrier est vivant
     * @return true si le guerrier est vivant false sinon
     */
    public boolean isAlive() {
        return !processes.isEmpty();
    }

    /**
     *  Ajoute un processus à la liste des processus du guerrier
     *
     * @param pc le pointeur d'instruction du processus
     */
    public void addProcess(int pc) {
        processes.add(new Process(pc));
    }

    /**
     * Retourne le prochain processus du guerrier
     *
     * @return le prochain processus du guerrier
     */
    public Process NextProcess() {
        return processes.poll();
    }

    /**
     * Retourne un processus au guerrier
     *
     * @param process le processus à retourner
     */
    public void returnProcess(Process process) {
        processes.add(process);
    }

    /**
     * Retourne la taille de la liste des processus du guerrier
     *
     * @return la taille de la liste des processus du guerrier
     */
    public int ProcessCount() {
        return processes.size();
    }


}