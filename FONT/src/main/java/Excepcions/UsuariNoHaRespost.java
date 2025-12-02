package Excepcions;

public class UsuariNoHaRespost extends RuntimeException {
    public UsuariNoHaRespost(String message) {
        super("L'usuari no ha respost a l'enquesta: " + message);
    }
}
