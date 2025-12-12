package Excepcions;

/**
 * Excepció que s’utilitza quan un usuari intenta accedir
 * a una resposta que no ha estat registrada prèviament.
 */
public class UsuariNoHaRespost extends RuntimeException {

    /**
     * Crea una nova excepció indicant que l’usuari
     * no ha respost a l’enquesta especificada.
     *
     * @param message identificador o informació de l’enquesta
     */
    public UsuariNoHaRespost(String message) {
        super("L'usuari no ha respost a l'enquesta: " + message);
    }
}
