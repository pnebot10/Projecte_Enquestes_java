package Excepcions;

/**
 * Excepció que s’utilitza quan es vol crear un usuari
 * amb un nom que ja existeix al sistema.
 */
public class UsuariJaExisteix extends UsuariExceptions {

    /**
     * Crea una nova excepció indicant que l’usuari
     * ja existeix al sistema.
     */
    public UsuariJaExisteix() {
        super();
    }

    /**
     * Crea una nova excepció indicant que l’usuari amb
     * el nom especificat ja existeix.
     *
     * @param s nom de l’usuari ja existent
     */
    public UsuariJaExisteix(String s) {
        super("L'usuari amb el nom usuari: " + s + " ja existeix.");
    }
}
