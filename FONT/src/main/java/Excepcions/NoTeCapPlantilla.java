package Excepcions;

/**
 * Excepció que s’utilitza quan un usuari no disposa
 * de cap plantilla associada.
 */
public class NoTeCapPlantilla extends RuntimeException {

    /**
     * Crea una nova excepció indicant que l’usuari
     * no té cap plantilla associada.
     */
    public NoTeCapPlantilla() {
        super("L'usuari no te cap plantilla");
    }
}

