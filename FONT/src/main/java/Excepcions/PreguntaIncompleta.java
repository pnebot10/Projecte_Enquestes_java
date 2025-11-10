package Excepcions;

public class PreguntaIncompleta extends PreguntaExcepcions {
    public PreguntaIncompleta(String message) {
        super("La pregunta de tipus "+ message + "esta incompleta");
    }
}
