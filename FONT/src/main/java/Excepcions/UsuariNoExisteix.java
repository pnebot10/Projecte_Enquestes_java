package Excepcions;

/**
 * Excepció que s’utilitza quan es vol accedir a un usuari
 * que no existeix al sistema.
 */
public class UsuariNoExisteix extends UsuariExceptions {

    /**
     * Crea una nova excepció indicant que l’usuari amb
     * el nom especificat no existeix.
     *
     * @param usuari nom o identificador de l’usuari inexistent
     */
    public UsuariNoExisteix(String usuari) {
        super("L'usuari: " + usuari + " no existeix");
    }

    /**
     * Crea una nova excepció d’usuari no existent sense
     * informació addicional.
     */
    public UsuariNoExisteix() {
        super();
    }
}

