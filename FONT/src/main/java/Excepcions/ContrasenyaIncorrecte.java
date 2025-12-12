package Excepcions;

/**
 * Excepció que s’utilitza quan la contrasenya introduïda per un usuari
 * no és correcta durant el procés d’inici de sessió.
 */
public class ContrasenyaIncorrecte extends UsuariExceptions {

    /**
     * Crea una nova excepció indicant que la contrasenya proporcionada
     * no és correcta.
     */
    public ContrasenyaIncorrecte() {
        super("La contrasenya es incorrecte");
    }
}

