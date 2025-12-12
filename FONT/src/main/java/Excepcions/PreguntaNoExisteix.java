package Excepcions;

/**
 * Excepció que s’utilitza quan es vol accedir a una pregunta
 * que no existeix dins d’una enquesta.
 */
public class PreguntaNoExisteix extends PreguntaExcepcions {

    /**
     * Crea una nova excepció indicant que la pregunta amb el text
     * i l’identificador especificats no existeix.
     *
     * @param question text de la pregunta inexistent
     * @param id identificador de la pregunta inexistent
     */
    public PreguntaNoExisteix(String question, int id) {
        super("La pregunta: " + question + " amb id: " + id + " no existeix");
    }

    /**
     * Crea una nova excepció indicant que la pregunta amb
     * l’identificador especificat no existeix.
     *
     * @param id identificador de la pregunta inexistent
     */
    public PreguntaNoExisteix(int id) {
        super("La pregunta amb id: " + id + " no existeix");
    }
}
