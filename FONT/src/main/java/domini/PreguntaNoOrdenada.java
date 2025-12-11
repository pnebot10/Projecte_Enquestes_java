package domini;

import java.util.ArrayList;
import Excepcions.*;
/**
 * Representa una pregunta de tipus noOrdenada dins d'una enquesta.
 *
 * <p>Aquesta classe és una subclasse abstracta de {@link Pregunta} i implementa
 * el comportament comú per als dos tipus de preguntes NoOrdenades</p>
 */
public abstract class PreguntaNoOrdenada extends Pregunta {
    /**Conjunt d'opcions de resposta disponibles per a aquesta pregunta.*/
    private ArrayList<String> opcions;

    /**
     * Constructora buida de la classe PreguntaNoOrdenada.
     * Es crea una instància sense inicialitzar cap atribut.
     */
    public PreguntaNoOrdenada() {
        super();
        this.opcions = new ArrayList<>();
    }

    /**
    * Constructora amb paràmetres de la classe PreguntaNoOrdenada.
    *
    * Crea i inicialitza la pregunta amb el seu text, si és obligatòria o no,
    * i el conjunt d'opcions disponibles que l'usuari pot seleccionar.
    *
    * @param pregunta el text de la pregunta
    * @param obligatori indica si la pregunta és obligatòria ({@code true}) o opcional ({@code false})
    * @param op el conjunt d'opcions de resposta disponibles per a aquesta pregunta
    */
    public PreguntaNoOrdenada(String pregunta, boolean obligatori, ArrayList<String> op) {
        super(pregunta, obligatori);
        this.opcions = op;
    }

    /**
     * Constructora amb paràmetres de la classe PreguntaNoOrdenada.
     * @param id identificador de la pregunta
     * @param pregunta el text de la pregunta
     * @param obligatori indica si la pregunta és obligatòria ({@code true}) o opcional ({@code false})
     * @param op el conjunt d'opcions de resposta disponibles per a aquesta pregunta
     */
    public PreguntaNoOrdenada(int id, String pregunta, boolean obligatori, ArrayList<String> op) {
        super(id,pregunta, obligatori);
        this.opcions = op;
    }

    /**
     * Retorna la informació de la pregunta en format exportable.
     *
     * Les subclasses han d'implementar aquest mètode per definir com es
     * representa la pregunta en format de text.
     *
     * @return una cadena amb la informació exportable de la pregunta.
     */
    public abstract String getInfoExportar();

    /**
     * Esborra totes les respostes associades a aquesta pregunta.
     * També elimina la relació entre resposta i l'usuari que ha respost la pregunta.
     */
    public abstract void esborrarPregunta();

    /**
     * Retorna el conjunt d'opcions de resposta disponibles per a aquesta pregunta.
     *
     * @return un conjunt amb totes les opcions possibles de resposta.
     */
    public ArrayList<String> getOpcions() {
        return opcions;
    }

    /**
     * Afegeix una nova opció de resposta al conjunt d'opcions de la pregunta.
     *
     * @param opcio la nova opció que es vol afegir.
     */
    public void setOpcio(String opcio) {
        opcions.add(opcio);
    }

    /**
     * Calcula la distància entre dues respostes.
     *
     * El mètode s'utilitza per al càlcul de similituds en processos d'anàlisi
     * com l'agrupament de respostes (clustering). El tipus de distància depèn del
     * tipus de pregunta (per exemple, distància numèrica o comparació de text).
     *
     * @param r1 la primera resposta a comparar.
     * @param r2 la segona resposta a comparar.
     * @return el valor numèric que representa la distància entre les dues respostes.
     */
    public abstract double distance(Resposta<?> r1, Resposta<?> r2);

    /**
     * Calcula el centre (centroid) d'un conjunt de respostes.
     *
     * @param respostes la llista de respostes de les quals es vol calcular el centroid.
     * @return la resposta que representa el centroid del conjunt.
     */
    public abstract Resposta<?> calculaCentroid(ArrayList<Resposta<?>> respostes);

    /**
     * Crea una nova resposta per a aquesta pregunta.
     *
     * Les subclasses han d'implementar aquest mètode per instanciar una
     * resposta del tipus de pregunta (numèrica, de text, múltiple, etc.).
     *
     * @param resp l'objecte resposta de la pregunta.
     * @param usuariActual l'usuari que ha respost la pregunta.
     * @return l'objecte Resposta creat i associat a la pregunta.
     */
    public abstract Resposta<?> crearResposta (Object resp, Usuari usuariActual);

    /**
     * Verifica si una resposta és vàlida segons les regles de la pregunta.
     *
     * Les subclasses han d'implementar aquest mètode per definir els criteris
     * específics de validació segons el tipus de pregunta.
     *
     * @param resp l'objecte resposta que es vol validar.
     * @return {@code true} si la resposta és vàlida, {@code false} en cas contrari.
     * @throws NumberFormatException si la resposta no té el format numèric correcte (si s'aplica).
     * @throws FormatRespostaIncorrecte si la resposta no compleix els requisits específics de format.
     */
    public abstract boolean isRespostaValida(Object resp)throws FormatRespostaIncorrecte, NumberFormatException;

    /**
     * Permet obtenir la informació de la pregunta en format string.
     * @param mostrarResposta boolea q ens indica si volem imprimir les respostes
     * @param username string que ens indica l'username de l'usuari del que volem imprimir la resposta
     * @return la informació de la pregunta en format String.
     */
    public abstract String preguntaToString(boolean mostrarResposta, String username);
}
