package Excepcions;

public class NoExisteixTipusPregunta extends RuntimeException {
    public NoExisteixTipusPregunta(String message) {
        super("No existeix el tipus de pregunta: "+message);
    }
}
