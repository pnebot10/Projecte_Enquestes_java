package Excepcions;

public class UsuariNoTePermis extends RuntimeException {
    public UsuariNoTePermis(String message) {
        super("L'usuari no te rol de " + message + " en aquesta enquesta.");
    }
}
