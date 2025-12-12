package Excepcions;

/**
 * Excepció que s’utilitza quan es fa referència a un tipus de pregunta
 * que no existeix o no està suportat pel sistema.
 */
public class NoExisteixTipusPregunta extends RuntimeException {

    /**
     * Crea una nova excepció indicant que el tipus de pregunta
     * especificat no existeix.
     *
     * @param message identificador o nom del tipus de pregunta inexistent
     */
    public NoExisteixTipusPregunta(String message) {
        super("No existeix el tipus de pregunta: " + message);
    }
}

