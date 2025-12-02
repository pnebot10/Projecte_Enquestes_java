package Excepcions;

public class RolJaAssociat extends RuntimeException {
    public RolJaAssociat(String message) {
        super("L'usuari i l'enquesta ja estan associats amb aquest rol " + message);
    }
}
