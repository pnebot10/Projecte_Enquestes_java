package Excepcions;

public class NoTeCapPlantilla extends RuntimeException {
    public NoTeCapPlantilla(String message) {
        super("L'usuari no te cap plantilla");
    }
}
