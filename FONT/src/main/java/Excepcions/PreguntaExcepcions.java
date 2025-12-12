package Excepcions;

/**
 * Excepció base per a tots els errors relacionats amb les preguntes.
 * <p>
 * Aquesta classe serveix com a superclasse de les excepcions
 * específiques associades a la gestió de preguntes.
 */
public class PreguntaExcepcions extends RuntimeException {

    /**
     * Crea una nova excepció de pregunta amb el missatge especificat.
     *
     * @param message missatge descriptiu de l’error
     */
    public PreguntaExcepcions(String message) {
        super(message);
    }
}
