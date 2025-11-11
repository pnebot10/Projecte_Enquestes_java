package Excepcions;

public class NoTeCapPlantilla extends RuntimeException {
    public NoTeCapPlantilla() {
        super("L'usuari no te cap plantilla");
    }
}
