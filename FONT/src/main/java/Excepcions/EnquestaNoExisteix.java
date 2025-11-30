package Excepcions;

public class EnquestaNoExisteix extends RuntimeException {
    public EnquestaNoExisteix(String message) {
        super("No existeix l'enquesta " + message);
    }
}
