package Excepcions;

/**
 * Excepció que s’utilitza quan un usuari no té cap enquesta
 * associada al seu perfil.
 */
public class NoTeCapEnquesta extends EnquestaExceptions {

    /**
     * Crea una nova excepció indicant que l’usuari no disposa
     * de cap enquesta associada.
     */
    public NoTeCapEnquesta() {
        super("No tens cap enquesta ");
    }
}
