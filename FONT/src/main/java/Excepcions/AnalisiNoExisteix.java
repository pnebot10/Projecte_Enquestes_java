package Excepcions;

public class AnalisiNoExisteix extends RuntimeException {
    public AnalisiNoExisteix(int id) {
        super("No existeix l'anàlisi per l'enquesta " + id);
    }
}
