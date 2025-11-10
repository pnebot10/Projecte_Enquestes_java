package Excepcions;

public class PreguntaJaExisteix extends RuntimeException {
    public PreguntaJaExisteix(String question, int id) {
        super("La pregunta: "+question+"amb id: "+ id +" no existeix");
    }
}
