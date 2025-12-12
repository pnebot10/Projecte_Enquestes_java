package Excepcions;

/**
 * Excepció que s’utilitza quan el format d’una resposta
 * no és vàlid o no compleix els requisits esperats.
 */
public class FormatRespostaIncorrecte extends RuntimeException {

    /**
     * Crea una nova excepció indicant que el format de la resposta
     * és incorrecte.
     *
     * @param message missatge descriptiu de l’error de format
     */
    public FormatRespostaIncorrecte(String message) {
        super(message);
    }
}
