package Excepcions;

/**
 * Excepció que s’utilitza quan no hi ha prou respostes
 * per poder realitzar una anàlisi d’enquesta.
 */
public class NoHiHaRespostesSuficients extends RuntimeException {

    /**
     * Crea una nova excepció indicant que el nombre de respostes
     * disponibles no és suficient per dur a terme l’anàlisi.
     *
     * @param message missatge descriptiu de la causa de l’error
     */
    public NoHiHaRespostesSuficients(String message) {
        super(message);
    }
}

