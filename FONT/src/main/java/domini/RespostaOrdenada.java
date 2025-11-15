package domini;

import java.util.Objects;

/**
 * Representa una resposta associada a una pregunta de tipus {@link PreguntaOrdenada}.
 *
 * <p>El valor de la resposta és un {@code Integer} que indica la posició de l'opció
 * seleccionada dins la llista d’opcions de la pregunta, començant per 1 fins a n.</p>
 *
 * <p>Aquesta classe concreta implementa els mètodes definits a {@link Resposta},
 * adaptats a preguntes d’elecció ordenada. També gestiona la relació entre la resposta,
 * la pregunta i l’usuari que la genera.</p>

 */
public class RespostaOrdenada extends Resposta<Integer> {

    /** Valor de la resposta, representant la posició de l'opció seleccionada.
     * Aquest valor és un Integer que va des de 0 fins a n-1, on n és el nombre d’opcions
     * disponibles a la pregunta associada.
     */
    private Integer answer;
    /** Pregunta de tipus ordenada a la qual està associada aquesta resposta. */
    private PreguntaOrdenada pregunta;

    /**
     * Creadora per defecte que crea una resposta ordenada sense cap valor associat.
     */
    public RespostaOrdenada() {}

    /**
     * La constructora crea i inicialitza una respostaOrdenada amb l'integer indicat per paràmetre
     * i estableix les referències a la pregunta i a l’usuari que l’han generada.
     *
     * @param answer  el contingut textual de la resposta introduïda per l’usuari.
     * @param pregunta la pregunta de tipus text a la qual pertany aquesta resposta.
     * @param usuari  l’usuari que ha respost la pregunta.
     */
    public RespostaOrdenada(Integer answer, PreguntaOrdenada pregunta, Usuari usuari) {
        super(usuari);
        this.answer = answer;
        this.pregunta = pregunta;
    }

    /**
     * Desassocia aquesta resposta de la seva pregunta.
     * Aquest mètode fa que la resposta deixi d’apuntar a la pregunta
     */
    public void esborrarRespostaEspecific() {
        pregunta = null;
    }

    /** Setter de la resposta
     * @param answer Integer amb la resposta
     */
    public void setAnswer(Integer answer) { this.answer = answer; }

    /** Getter de la resposta
     * @return Integer amb la resposta
     */
    public Integer getAnswer() { return answer; }

    @Override
    /**
     * Retorna la pregunta a la qual està associada aquesta resposta.
     * @return L’objecte Pregunta al qual pertany la resposta.
     */
    public Pregunta getPregunta() { return pregunta; }

    /** Getter específic que retorna la pregunta com a PreguntaOrdenada
     * @return la pregunta associada a aquesta resposta
     */
    public PreguntaOrdenada getPreguntaOrdenada() { return pregunta; }

    /** Mètode que retorna la resposta en format String
     * @return Retorna un String amb la resposta de la forma:
     * 4314 Sent aixo un String.
     */
    public String answerToString() {
        return pregunta.getOpcions().get(answer - 1);
    }
    /**
     * Compara si dues respostes múltiples són iguals.
     * @param o Objecte a comparar.
     * @return True si són iguals, False altrament.
     */
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        // 2. Converteix l'objecte i compara els 3 camps
        RespostaOrdenada rN = (RespostaOrdenada) o; // Canvia 'RespostaNumeric' pel nom de la teva classe

        // Objects.equals gestiona els nulls de manera segura
        return Objects.equals(this.answer, rN.getAnswer()) &&
             //   Objects.equals(getUsuari(), rN.getUsuari()) &&
                Objects.equals(this.pregunta.getIdPregunta(), rN.getPreguntaOrdenada().getIdPregunta());
    }
    /**
     * Retorna el valor hash de la resposta múltiple.
     * @return Valor del hash calculat.
     */
    public int hashCode() {
        return Objects.hash(answer/*, getUsuari()*/, pregunta);
    }
}
