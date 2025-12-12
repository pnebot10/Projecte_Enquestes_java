package Excepcions;

/**
 * Excepció que s’utilitza quan es vol associar un rol a un usuari
 * i una enquesta amb una combinació que ja existeix.
 */
public class RolJaAssociat extends RuntimeException {

    /**
     * Crea una nova excepció indicant que l’usuari i l’enquesta
     * ja estan associats amb el rol especificat.
     *
     * @param message informació addicional sobre el rol ja associat
     */
    public RolJaAssociat(String message) {
        super("L'usuari i l'enquesta ja estan associats amb aquest rol " + message);
    }
}
