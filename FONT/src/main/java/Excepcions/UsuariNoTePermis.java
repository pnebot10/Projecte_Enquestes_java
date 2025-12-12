package Excepcions;

/**
 * Excepció que s’utilitza quan un usuari intenta realitzar
 * una acció per a la qual no té permisos suficients.
 */
public class UsuariNoTePermis extends RuntimeException {

    /**
     * Crea una nova excepció indicant que l’usuari
     * no disposa del rol necessari en una enquesta concreta.
     *
     * @param message rol requerit o informació addicional del permís
     */
    public UsuariNoTePermis(String message) {
        super("L'usuari no te rol de " + message + " en aquesta enquesta.");
    }
}
