package Excepcions;

/**
 * Excepció que s’utilitza quan un usuari intenta respondre
 * una pregunta que ja ha estat contestada prèviament.
 */
public class UsuariJaHaRespostPregunta extends UsuariExceptions {

    /**
     * Crea una nova excepció indicant que l’usuari
     * ja ha respost la pregunta.
     */
    public UsuariJaHaRespostPregunta() {
        super();
    }

    /**
     * Crea una nova excepció indicant que l’usuari
     * ja ha respost una pregunta concreta.
     *
     * @param s identificador o informació de la pregunta ja resposta
     */
    public UsuariJaHaRespostPregunta(String s) {
        super("L'usuari ja ha respost la pregunta " + s + ".");
    }
}
