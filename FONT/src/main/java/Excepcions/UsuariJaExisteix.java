package Excepcions;

public class UsuariJaExisteix extends UsuariExceptions {
    public UsuariJaExisteix() {
        super();
    }
    public UsuariJaExisteix(String s) {
        super("L'usuari amb el nom usuari: " + s +" ja existeix.");
    }
}
