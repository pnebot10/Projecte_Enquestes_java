package Excepcions;

/**
 * Excepció que s’utilitza quan es vol accedir a un anàlisi d’enquesta
 * que no existeix al sistema.
 */
public class AnalisiNoExisteix extends RuntimeException {

    /**
     * Crea una nova excepció indicant que no existeix cap anàlisi
     * associat a l’enquesta amb l’identificador indicat.
     *
     * @param id identificador de l’enquesta per la qual no existeix l’anàlisi
     */
    public AnalisiNoExisteix(int id) {
        super("No existeix l'anàlisi per l'enquesta " + id);
    }
}