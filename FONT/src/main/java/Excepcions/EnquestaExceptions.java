package Excepcions;

/**
 * Excepció base per a tots els errors relacionats amb la gestió d’enquestes.
 * <p>
 * Aquesta classe s’utilitza com a superclasse de les excepcions específiques
 * associades a les operacions sobre enquestes.
 */
public class EnquestaExceptions extends RuntimeException {

    /**
     * Crea una nova excepció d’enquesta amb el missatge especificat.
     *
     * @param message missatge descriptiu de l’error
     */
    public EnquestaExceptions(String message) {
        super(message);
    }
}

