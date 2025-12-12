package Excepcions;

/**
 * Excepció que s’utilitza quan una pregunta no conté
 * tota la informació necessària per ser creada o utilitzada.
 */
public class PreguntaIncompleta extends PreguntaExcepcions {

    /**
     * Crea una nova excepció indicant que una pregunta
     * d’un determinat tipus està incompleta.
     *
     * @param message tipus de pregunta que es troba incompleta
     */
    public PreguntaIncompleta(String message) {
        super("La pregunta de tipus " + message + " està incompleta");
    }
}
