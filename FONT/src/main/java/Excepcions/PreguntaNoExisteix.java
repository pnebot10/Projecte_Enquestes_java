package Excepcions;

public class PreguntaNoExisteix extends PreguntaExcepcions {
    public PreguntaNoExisteix(String question, int id) {
        super("La pregunta: "+question+"amb id: "+ id +" no existeix");
    }
    public PreguntaNoExisteix(int id) {
        super("La pregunta amb id: "+ id +" no existeix");
    }
}
