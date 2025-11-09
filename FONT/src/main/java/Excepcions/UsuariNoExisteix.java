package Excepcions;

public class UsuariNoExisteix extends UsuariExceptions {
    public UsuariNoExisteix(String usuari) {
        super("l'usuari: "+ usuari + " no existeix");
    }
    public UsuariNoExisteix() {}
}
