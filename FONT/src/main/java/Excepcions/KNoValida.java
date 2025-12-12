package Excepcions;

/**
 * Excepció que s’utilitza quan el valor de {@code k} proporcionat
 * per a un procés d’anàlisi o clustering no és vàlid.
 */
public class KNoValida extends RuntimeException {

    /**
     * Crea una nova excepció indicant que el valor de {@code k}
     * no compleix les condicions requerides.
     *
     * @param message missatge descriptiu de l’error
     */
    public KNoValida(String message) {
        super(message);
    }
}

