package Excepcions;

/**
 * Excepció que s’utilitza quan es vol crear una pregunta
 * que ja existeix dins d’una enquesta.
 */
public class PreguntaJaExisteix extends RuntimeException {

    /**
     * Crea una nova excepció indicant que la pregunta amb el text
     * i l’identificador especificats ja existeix.
     *
     * @param question text de la pregunta ja existent
     * @param id identificador de la pregunta ja existent
     */
    public PreguntaJaExisteix(String question, int id) {
        super("La pregunta: " + question + " amb id: " + id + " ja existeix");
    }
}
