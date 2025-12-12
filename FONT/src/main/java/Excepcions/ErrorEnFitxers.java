package Excepcions;

/**
 * Excepció que s’utilitza quan es produeix un error relacionat
 * amb l’accés o la manipulació de fitxers del sistema.
 */
public class ErrorEnFitxers extends RuntimeException {

    /**
     * Crea una nova excepció indicant un error en el tractament
     * de fitxers.
     *
     * @param message missatge descriptiu de l’error produït
     */
    public ErrorEnFitxers(String message) {
        super(message);
    }
}
