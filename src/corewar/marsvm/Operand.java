package corewar.marsvm;


    /**
     * la classe Operand represente un operande d'une instruction
     */
public class Operand {

    /**
     * la valeur de l'opérande
     */
    private int value;
    
    /**
     * le mode de l'opérande
     */
    private Mode mode;

    /**
     * les differents modes d'adressage
     */
    public enum Mode {IMMEDIAT, DIRECCT, INDIRECT};
    
    /**
     * Constructeur de la classe Operand
     * 
     * @param value la valeur de l'opérande
     * @param mode le mode de l'opérande
     */
    public Operand(int value, Mode mode){
        this.value = value;
        this.mode = mode;
    }


    /**
     * Retourne la valeur de l'opérande
     * 
     * @return la valeur de l'opérande
     */
    public int getValue() {
        return this.value;
    }

    /**
     * Retourne le mode de l'operande
     * 
     * @return le mode de l'operande
     */
    public Mode getMode() {
        return this.mode;
    }
}