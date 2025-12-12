package domini;
import java.util.ArrayList;
import Excepcions.*;

/**
 * Representa una pregunta genèrica dins d'una enquesta.
 *
 * <p>Aquesta classe abstracta defineix l'estructura bàsica i el comportament comú
 * de totes les preguntes del sistema (com ara les de tipus numèric, de text o d'opcions múltiples).
 * Cada subclasse concreta implementa la seva pròpia manera de gestionar respostes,
 * calcular distàncies i crear instàncies de {@link Resposta}.</p>
 *
 */
public abstract class Pregunta {
    /** Identificador únic de la pregunta. */
    private int idPregunta;
    /** Contingut textual de la pregunta. */
    private String question;
    /** Indica si la pregunta és obligatòria o opcional. */
    private boolean obligatori;

    /**
     * Creadora per defecte que crea una pregunta sense cap valor associat.
     */
    public Pregunta(){}

    //Constructor
    /**
     * La constructora crea i inicialitza una pregunta amb els paràmetres indicats.
     *
     * @param question el contingut textual de la pregunta.
     * @param obligatori indica si la pregunta és obligatòria o no.
     */
    public Pregunta(String question,boolean obligatori) {
        this.question = question;
        this.obligatori = obligatori;
        this.idPregunta = -1;
    }

    /**
     * La constructora crea i inicialitza una pregunta amb els paràmetres indicats.
     *
     * @param id l'identificador únic de la pregunta dins l'enquesta.
     * @param question el contingut textual de la pregunta.
     * @param obligatori indica si la pregunta és obligatòria o no.
     */
    public Pregunta(int id,String question,boolean obligatori){
        this.idPregunta = id;
        this.question = question;
        this.obligatori = obligatori;
    }
    //Setter
    /**
     * Assigna l'atribut obligatòri de la pregunta.
     *
     * @param obligatori valor booleà que indica si la pregunta és obligatòria ({@code true})
     *                   o opcional ({@code false}).
     */
    public void setObligatori(boolean obligatori) {
        this.obligatori = obligatori;
    }

    /**
     * Assigna un identificador únic a la pregunta.L'identificador es genera automàticament incrementant el valor
     * màxim global d'identificadors de preguntes.
     * @param id l'id de la pregunta.
     */
    public void setIdPregunta(int id) {
        this.idPregunta = id;
    }

    //Associar
    /**
     * Associa una resposta a aquesta pregunta.
     *
     * Les subclasses han d'implementar aquest mètode per definir com es gestiona
     * la relació entre la pregunta i la resposta, ja que pot variar segons el tipus
     * de pregunta (numèrica, text, etc.).
     *
     * @param r la resposta que s'ha d'associar a la pregunta.
     */
    public abstract void associarResposta(Resposta<?> r);

    //Getters
    /**
     * Retorna el contingut del boolea obligatori de la pregunta
     *
     * @return {@code true} si la pregunta és obligatòria, {@code false} en cas contrari.
     */
    public boolean getObligatori() {
        return obligatori;
    }

    /**
     * Retorna el text(pregunta) de la pregunta.
     *
     * @return el text de la pregunta.
     */
    public String getQuestion() {
        return question;
    }

    /**
     * Retorna l'identificador únic que identifica la pregunta.
     *
     * @return l'identificador de la pregunta.
     */
    public int getIdPregunta() {
        return idPregunta;
    }

    // Les subclasses han d'implementar aquest getter
    /**
     * Retorna la informació de la pregunta en el format exportable.
     *
     * Les subclasses han d'implementar aquest mètode per definir com es
     * representa cada tipus de pregunta en format de text.
     *
     * @return una cadena de text amb la informació exportable de la pregunta.
     */
    public abstract String getInfoExportar();


    /**
     * Retorna totes les respostes associades a aquesta pregunta.
     *
     * Les subclasses han d'especificar el tipus de llista retornada segons
     * el tipus de resposta (numèrica, text, etc.).
     *
     * @return una llista amb totes les respostes associades a la pregunta.
     */
    public abstract ArrayList<Resposta<?>> getRespostes();

    //Esborrar

    /**
     * Esborra totes les respostes associades a aquesta pregunta.
     * També elimina la relació entre resposta i l'usuari que ha respost la pregunta.
     */
    public abstract void esborrarPregunta();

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
     * Desassocia una resposta d'aquesta pregunta.Elimina la relació entre la pregunta i la resposta,
     * cosa que implicar l'eliminació de la resposta de la seva llista.
     *
     * @param r la resposta que es vol desassociar de la pregunta.
     */
    public abstract void desassociarResposta(Resposta<?> r);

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
    public boolean isRespostaValida(Object resp)throws NumberFormatException, FormatRespostaIncorrecte{
        return true;
    }

    /**
     * Permet obtenir la informació de la pregunta en format string.
     * @param mostrarResposta boolea q ens indica si volem imprimir les respostes
     * @param username string que ens indica l'username de l'usuari del que volem imprimir la resposta
     * @return la informació de la pregunta en format String.
     */
    public abstract String preguntaToString(boolean mostrarResposta, String username);

    /**
     * Retorna el nom de la classe concreta que implementa aquesta pregunta.
     * Per exemple: "PreguntaText", "PreguntaNumeric", etc.
     * @return el tipus en format string de la pregunta.
     */
    public String getTipus() {
        return this.getClass().getSimpleName();
    }
}
