package Excepcions;

/**
 * Excepció que s’utilitza quan es vol accedir a una plantilla
 * que no existeix al sistema.
 */
public class PlantillaNoExistent extends RuntimeException {

    /**
     * Crea una nova excepció indicant que la plantilla amb
     * l’identificador especificat no existeix.
     *
     * @param idPlantilla identificador de la plantilla inexistent
     */
    public PlantillaNoExistent(Integer idPlantilla) {
        super("La plantilla amb id: " + idPlantilla + " no existeix");
    }
}

