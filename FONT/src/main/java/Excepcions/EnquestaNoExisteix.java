package Excepcions;

/**
 * Excepció que s’utilitza quan es vol accedir a una enquesta
 * que no existeix al sistema.
 */
public class EnquestaNoExisteix extends RuntimeException {

    /**
     * Crea una nova excepció indicant que no existeix l’enquesta
     * identificada pel valor proporcionat.
     *
     * @param message identificador o informació de l’enquesta inexistent
     */
    public EnquestaNoExisteix(String message) {
        super("No existeix l'enquesta " + message);
    }
}

