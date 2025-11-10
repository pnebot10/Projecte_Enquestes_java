package Excepcions;

public class PreguntaIncompleta extends RuntimeException {
    public PreguntaIncompleta(String message) {
        super("La pregunta de tipus "+ message + "esta incompleta");
    }
}
