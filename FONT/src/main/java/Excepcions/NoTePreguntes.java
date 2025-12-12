package Excepcions;

/**
 * Excepció que s’utilitza quan es vol realitzar una operació
 * sobre una enquesta que no conté cap pregunta.
 */
public class NoTePreguntes extends RuntimeException {

    /**
     * Crea una nova excepció indicant que l’enquesta
     * no té cap pregunta associada.
     */
    public NoTePreguntes() {
        super("L'enquesta no té cap pregunta");
    }
}

